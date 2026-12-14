package com.example.poc3.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfigs {

//    @Bean
//    UserDetailsService userDetailsService(){
//        UserDetails userDetails = User.withUsername("code")
//                .password("decode")
//                .authorities("read")
//                .build();
//        return new InMemoryUserDetailsManager(userDetails);
//    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }
}


