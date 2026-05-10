package com.yhown.lars.security.config;


import com.yhown.lars.security.delegation.DelegatedAuthenticationExceptionHandler;
import com.yhown.lars.security.delegation.DelegatedAuthorizationExceptionHandler;
import com.yhown.lars.security.filter.JwtAuthenticationFilter;
import com.yhown.lars.security.filter.RsaAuthenticationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;


@Configuration
@RequiredArgsConstructor
public class SecurityConfig {


    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final RsaAuthenticationFilter rsaAuthenticationFilter;
    private final DelegatedAuthenticationExceptionHandler delegatedAuthenticationExceptionHandler;
    private final DelegatedAuthorizationExceptionHandler delegatedAuthorizationExceptionHandler;


    @Bean
    public SecurityFilterChain defaultFilterChain(HttpSecurity httpSecurity) throws Exception {

        // 放行的接口
        String[] permitApi = {
                "auth/**",
                "/config/carousel/query-carousel",
                "/config/logo/query-logo",
                "/h5/**"
        };
        httpSecurity
                // 配置跨域。要在security里面配置，否则失效。
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                // 自定义认证规则。匹配规则：上下文路径后面的部分参与部分，上下文路径本身不参与匹配。
                // 例如servlet.context-path定义了上下文路径为/api
                // 访问127.0.0.1:8080/api/user/register-user时，/user/register-user会参与匹配，127.0.0.1:8080/api不会参与匹配
                .authorizeHttpRequests(authorize -> authorize
                        // 放行permitApi里面定义的所有接口
                        .requestMatchers(permitApi).permitAll()
                        // 其余接口不放行
                        .anyRequest().authenticated()
                )

                // 1. 先放 JWT 过滤器：所有带 Token 的请求在这里被解析
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                // 2. 再放 RSA 登录过滤器：专门处理 /login 请求
                .addFilterBefore(rsaAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)

                // 异常配置类
                .exceptionHandling(exceptionHandling -> exceptionHandling
                        .authenticationEntryPoint(delegatedAuthenticationExceptionHandler)
                        .accessDeniedHandler(delegatedAuthorizationExceptionHandler)
                )

                // 关闭默认表单登录。参数：Customizer.withDefaults()表示使用默认的表单登录。参数：AbstractHttpConfigurer::disable表示禁止表单登录
                .formLogin(AbstractHttpConfigurer::disable)
                // 关闭session
                .sessionManagement(AbstractHttpConfigurer::disable)
                // 关闭httpBasic。httpBasic：在每个请求头的Authorization部分，用base64对账号密码仅限编码
                .httpBasic(AbstractHttpConfigurer::disable)
                // 关闭csrf保护
                .csrf(AbstractHttpConfigurer::disable);

        return httpSecurity.build();
    }


    @Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }


    /**
     * 跨域配置
     */
    private CorsConfigurationSource corsConfigurationSource() {
        // Cors配置类
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowCredentials(true);
        // 使用setAllowedOrigin会出现IllegalArgumentException
        config.addAllowedOriginPattern("*");
        config.addAllowedHeader("*");
        config.addAllowedMethod("*");

        // 注册URL配置类
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }

}
