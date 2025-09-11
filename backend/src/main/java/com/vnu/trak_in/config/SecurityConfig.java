package com.vnu.trak_in.config;

import com.vnu.trak_in.security.AuthEntryPointJwt;
import com.vnu.trak_in.security.AuthTokenFilter;
import com.vnu.trak_in.security.JwtUtils;
import com.vnu.trak_in.user.entity.Role;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * TODO: Enable CSRF for more security
 */
@Configuration
public class SecurityConfig {
    private final AuthEntryPointJwt unauthorizedHandler;
    private JwtUtils jwtUtils;
    private UserDetailsService userDetailsService;

    public SecurityConfig (AuthEntryPointJwt unauthorizedHandler, JwtUtils jwtUtils, UserDetailsService userDetailsService) {
        this.unauthorizedHandler = unauthorizedHandler;
        this.jwtUtils = jwtUtils;
        this.userDetailsService = userDetailsService;
    }

    public AuthTokenFilter authTokenFilter() {
        return new AuthTokenFilter(this.jwtUtils, this.userDetailsService);
    }


    @Bean
    SecurityFilterChain filter(HttpSecurity http) throws Exception {
        http.csrf(AbstractHttpConfigurer::disable)
                .cors(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(req -> req.requestMatchers("/api/login").permitAll())
                .authorizeHttpRequests(req -> req.requestMatchers("/error").permitAll())
                .authorizeHttpRequests(req -> req.requestMatchers("/api/admin/**").hasAuthority(Role.ADMINISTRATOR.name))
                .authorizeHttpRequests(req -> req.requestMatchers("/api/volunteer/**").hasAuthority(Role.VOLUNTARY.name))
                .authorizeHttpRequests(req -> req.requestMatchers("/api/manager/**").hasAuthority(Role.MANAGER.name))
                .exceptionHandling(ex -> ex.authenticationEntryPoint(this.unauthorizedHandler))
                .addFilterBefore(this.authTokenFilter(), UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }
}
