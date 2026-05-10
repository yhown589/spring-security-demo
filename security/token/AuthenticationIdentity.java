package com.yhown.lars.security.token;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

public class AuthenticationIdentity implements Authentication {

    // 登录方式的账号：可以是用户名/手机号
    private final Object principal;

    // 登录方式的凭证：密码或验证码
    private final Object credentials;

    // 是否已认证
    private boolean authenticated;

    // 用户信息
    private Object details;

    // 用户拥有的权限
    private Collection<? extends GrantedAuthority> authorities;

    // 构造函数1：用于 Provider 接收到的“未认证”请求
    public AuthenticationIdentity(Object principal, Object credentials) {
        this.principal = principal;
        this.credentials = credentials;
        this.authenticated = false;
    }

    // 构造函数2：用于认证成功后，填充用户信息和权限
    public AuthenticationIdentity(Object principal, Object credentials, Object details, Collection<? extends GrantedAuthority> authorities) {
        this.principal = principal;
        this.credentials = credentials;
        this.details = details;
        this.authorities = authorities;
        this.authenticated = true; // 标记为已认证
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public Object getCredentials() {
        return credentials;
    }

    @Override
    public Object getDetails() {
        return details;
    }

    @Override
    public Object getPrincipal() {
        return principal;
    }

    @Override
    public boolean isAuthenticated() {
        return authenticated;
    }

    @Override
    public void setAuthenticated(boolean isAuthenticated) throws IllegalArgumentException {
        this.authenticated = isAuthenticated;
    }

    @Override
    public String getName() {
        return principal.toString();
    }
}