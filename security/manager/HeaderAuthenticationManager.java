package com.yhown.lars.security.manager;

import com.yhown.lars.security.provider.PasswordAuthenticationProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class HeaderAuthenticationManager implements AuthenticationManager {

    private final PasswordAuthenticationProvider passwordAuthenticationProvider;

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        // manager调用对应的provider进行认证
        return passwordAuthenticationProvider.authenticate(authentication);
    }
}
