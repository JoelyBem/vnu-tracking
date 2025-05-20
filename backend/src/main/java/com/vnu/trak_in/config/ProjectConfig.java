package com.vnu.trak_in.config;

import com.vnu.trak_in.administration.service.LoggingAspect;
import com.vnu.trak_in.security.JDBCUserDetailService;
import com.vnu.trak_in.user.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@EnableAspectJAutoProxy
@EnableScheduling
public class ProjectConfig {
    private final UserRepository userRepository;

    public ProjectConfig(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Bean
    public UserDetailsService userDetailsService() {
        return new JDBCUserDetailService(this.userRepository);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }

    @Bean
    public LoggingAspect aspect() {
        return new LoggingAspect();
    }
}
