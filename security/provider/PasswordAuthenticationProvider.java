package com.yhown.lars.security.provider;

import com.yhown.lars.security.token.PasswordAuthenticationToken;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PasswordAuthenticationProvider implements AuthenticationProvider {


    private final PasswordEncoder passwordEncoder;

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
//        // 这里的 authentication 就是 Filter 传过来的 PasswordAuthenticationToken
//        String rawPassword = (String) authentication.getCredentials();
//
//        // 使用 BCrypt 比对
//        if (passwordEncoder.matches(rawPassword, "数据库的密码")) {
//            // 认证成功，返回“已认证”状态的 Token
//            return new PasswordAuthenticationToken();
//        }
        throw new BadCredentialsException("账号或密码错误");
    }

    @Override
    public boolean supports(Class<?> authentication) {
        // 关键：只处理 PasswordAuthenticationToken 类型的请求
        return PasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
