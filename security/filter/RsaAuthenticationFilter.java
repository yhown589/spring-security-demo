package com.yhown.lars.security.filter;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.yhown.lars.security.token.AuthenticationIdentity;
import com.yhown.lars.security.manager.HeaderAuthenticationManager;
import com.yhown.lars.security.token.PasswordAuthenticationToken;
import com.yhown.lars.security.token.PhoneNumberAuthenticationToken;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.crypto.Cipher;
import java.io.IOException;
import java.security.PrivateKey;
import java.util.Base64;
import java.util.Map;
import java.util.Objects;

@RequiredArgsConstructor
@Component
public class RsaAuthenticationFilter extends OncePerRequestFilter {

    private final AuthenticationManager authenticationManager;
    private final ObjectMapper objectMapper;

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull FilterChain filterChain) throws ServletException, IOException {

        // 1. 拦截逻辑：只处理 POST 方式的 /login 路径
        if (!"/login".equals(request.getRequestURI()) || !"POST".equalsIgnoreCase(request.getMethod())) {
            filterChain.doFilter(request, response);
            return;
        }

        // 2. 包装 Request 以支持多次读取 Body (因为 JSON 解析会消耗掉输入流)
        CachedBodyHttpServletRequest wrappedRequest = new CachedBodyHttpServletRequest(request);

        try {
            // 3. 解析请求体
            Map<String, String> loginData = objectMapper.readValue(wrappedRequest.getInputStream(), Map.class);
            String loginType = loginData.get("type"); // 前端区分：password 或 mobile

            Authentication authResult;

            if ("mobile".equals(loginType)) {
                // 手机号登录逻辑
                String phone = loginData.get("phone");
                String code = loginData.get("code");
                authResult = authenticationManager.authenticate(new PhoneNumberAuthenticationToken(phone, code));
            } else {
                // 账号密码登录逻辑
                String username = loginData.get("username");
                String encryptedPassword = loginData.get("password");

                // 从 Session 获取私钥并解密
                PrivateKey privateKey = (PrivateKey) request.getSession().getAttribute("RSA_PRIVATE_KEY");
                String rawPassword = rsaDecrypt(encryptedPassword, privateKey);

                // 封装成未认证的 Token
                authResult = authenticationManager.authenticate(new PasswordAuthenticationToken(username, rawPassword));
            }

            // 4. 认证成功：存入 SecurityContext
            SecurityContextHolder.getContext().setAuthentication(authResult);

            // 5. 核心逻辑：生成 JWT 并返回
            // 这里可以调用你的 JwtUtils 生成 token，然后写回 Response 或放入 Header
            String token = generateJwt(authResult);
            response.setHeader("Authorization", "Bearer " + token);

            // 认证成功后通常不需要向下执行其它 Filter，直接返回成功响应
            writeResponse(response, "Login Success", token);

        } catch (Exception e) {
            log.error("Authentication failed: {}", e.getMessage());
            handleException(response, e);
        }

    }

    private String rsaDecrypt(String encrypted, PrivateKey privateKey) throws Exception {
        if (privateKey == null) throw new BadCredentialsException("密钥已过期，请刷新页面重试");
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        byte[] decoded = Base64.getDecoder().decode(encrypted);
        return new String(cipher.doFinal(decoded));
    }

    private void writeResponse(HttpServletResponse response, String msg, Object data) throws IOException {
        response.setContentType("application/json;charset=UTF-8");
        // 这里根据你的 Result 结构封装
        response.getWriter().write(objectMapper.writeValueAsString(Map.of("code", 200, "msg", msg, "data", data)));
    }
}
