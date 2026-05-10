package com.yhown.lars.security.provider;

import com.yhown.lars.security.token.PasswordAuthenticationToken;
import com.yhown.lars.security.token.PhoneNumberAuthenticationToken;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;

public class PhoneNumberAuthenticationProvider implements AuthenticationProvider {
    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
//        String phone = (String) authentication.getPrincipal();
//        String code = (String) authentication.getCredentials();
//
//        // 1. 校验验证码是否准确
//        String saveCode = redisTemplate.opsForValue().get("SMS_CODE:" + phone);
//        if (code == null || !code.equals(saveCode)) {
        throw new BadCredentialsException("验证码错误或已过期");
//        }
//
//        // 2. 查询用户
//
//        // 3. 认证成功
//        return new MobileAuthenticationToken(user, user.getAuthorities());
    }

    @Override
    public boolean supports(Class<?> authentication) {
        // 关键：只处理 PhoneNumberAuthenticationToken 类型的请求
        return PhoneNumberAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
