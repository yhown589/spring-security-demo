package com.yhown.lars.security.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@RequiredArgsConstructor
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        // 1. 如果是登录接口，直接跳过此过滤器，交给后面的 RsaAuthenticationFilter 处理
        if ("/login".equals(request.getRequestURI())) {
            filterChain.doFilter(request, response);
            return;
        }

        // 2. 从 Header 中获取 Token
        String token = request.getHeader("Authorization");
        if (token != null && token.startsWith("Bearer ")) {
//            token = token.substring(7);
//            if (jwtUtils.validateToken(token)) {
//                // 3. 解析并构建 AuthenticationIdentity 存入上下文
//                AuthenticationIdentity auth = jwtUtils.parseToken(token);
//                SecurityContextHolder.getContext().setAuthentication(auth);
//            }
        }

        filterChain.doFilter(request, response);
    }
}
