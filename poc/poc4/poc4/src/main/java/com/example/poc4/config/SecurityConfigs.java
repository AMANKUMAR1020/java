package com.example.poc4.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfigs {

    @Bean
    SecurityFilterChain configre(HttpSecurity httpSecurity) throws Exception {
        return httpSecurity
                .httpBasic(Customizer.withDefaults())
                .authorizeHttpRequests(request ->
                                request
                                        .anyRequest()
                                        .hasAnyRole("Admin", "Manager")
//                          .hasRole("Admin")
//                          .hasAnyAuthority("read","write")
//                          .hasAuthority("write")
//                          .permitAll()
//                        .authenticated()
                )
                .build();

//        return httpSecurity.build();

    }

    @Bean
    UserDetailsService userDetailsService(){
        InMemoryUserDetailsManager inMemoryUserDetailsManager = new InMemoryUserDetailsManager();

        UserDetails userDetails = User.withUsername("code")
                .password("decode")
//                .roles("Manager")
                .authorities("ROLE_Manager")
//                .authorities("read")
                .build();

        UserDetails userDetails1 = User.withUsername("code1")
                .password("decode1")
//                .roles("Admin")
                .authorities("ROLE_Admin")
//                .authorities("write")
                .build();

        inMemoryUserDetailsManager.createUser(userDetails);
        inMemoryUserDetailsManager.createUser(userDetails1);

        return inMemoryUserDetailsManager;
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }
}












//package com.example.poc4.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.crypto.password.NoOpPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.provisioning.InMemoryUserDetailsManager;
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//public class SecurityConfigs {
//
//    @Bean
//    SecurityFilterChain configre(HttpSecurity httpSecurity) throws Exception {
//        return httpSecurity
//                .httpBasic(Customizer.withDefaults())
//                .authorizeHttpRequests(request ->
//                                request
//                                        .anyRequest()
//                                        .hasAnyAuthority("read","write")
////                          .hasAuthority("write")
////                          .permitAll()
////                        .authenticated()
//                )
//                .build();
//
////        return httpSecurity.build();
//
//    }
//
//    @Bean
//    UserDetailsService userDetailsService(){
//        InMemoryUserDetailsManager inMemoryUserDetailsManager = new InMemoryUserDetailsManager();
//
//        UserDetails userDetails = User.withUsername("code")
//                .password("decode")
//                .authorities("read")
//                .build();
//
//        UserDetails userDetails1 = User.withUsername("code1")
//                .password("decode1")
//                .authorities("write")
//                .build();
//
//        inMemoryUserDetailsManager.createUser(userDetails);
//        inMemoryUserDetailsManager.createUser(userDetails1);
//
//        return inMemoryUserDetailsManager;
//    }
//
//    @Bean
//    PasswordEncoder passwordEncoder() {
//        return NoOpPasswordEncoder.getInstance();
//    }
//}

















//package com.example.poc4.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.crypto.password.NoOpPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.provisioning.InMemoryUserDetailsManager;
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//public class SecurityConfigs {
//
//    @Bean
//    SecurityFilterChain configre(HttpSecurity httpSecurity) throws Exception {
//          return httpSecurity
//                  .httpBasic(Customizer.withDefaults())
//                  .authorizeHttpRequests(request ->
//                  request
//                          .anyRequest().hasAnyAuthority("read","write")
////                          .hasAuthority("write")
////                          .permitAll()
////                        .authenticated()
//                  )
//                  .build();
//
////        return httpSecurity.build();
//
//    }
//
//    @Bean
//    UserDetailsService userDetailsService(){
//        UserDetails userDetails = User.withUsername("code")
//                .password("decode")
//                .authorities("read")
//                .build();
//        return new InMemoryUserDetailsManager(userDetails);
//    }
//
//    @Bean
//    PasswordEncoder passwordEncoder() {
//        return NoOpPasswordEncoder.getInstance();
//    }
//}
//
//
