package com.examly.springapp.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.web.servlet.FilterRegistrationBean;

@Configuration
public class SecurityConfig {

    @Bean
    public FilterRegistrationBean<JwtFilter> jwtFilter() {

        FilterRegistrationBean<JwtFilter> registrationBean =
                new FilterRegistrationBean<>();

        registrationBean.setFilter(new JwtFilter());

        // 🔓 Public endpoints (NO TOKEN REQUIRED)
        registrationBean.addUrlPatterns(
                "/doctors/*",
                "/patients/*",
                "/appointments/*",
                "/medicalrecords/*"
        );

        registrationBean.setOrder(1); // priority

        return registrationBean;
    }
}
