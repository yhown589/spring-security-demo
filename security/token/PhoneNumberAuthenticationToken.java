package com.yhown.lars.security.token;

import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

public class PhoneNumberAuthenticationToken extends AuthenticationIdentity {

    public PhoneNumberAuthenticationToken(Object principal, Object credentials) {
        super(principal, credentials);
    }

    public PhoneNumberAuthenticationToken(Object principal, Object credentials, Object details, Collection<? extends GrantedAuthority> authorities) {
        super(principal, credentials, details, authorities);
    }
}
