package com.example.newjwtself.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {


//        http
//                .csrf(csrf -> csrf.disable())
//                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers("/employees/**", "/welcome/**","/login,").permitAll() // Allow your endpoints
//                        .anyRequest().authenticated()
//                );

        

            @Bean
            public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
                http
                        //For cross site We need to diable if Basic auth or jwt is enabled
                        .csrf(csrf -> csrf.disable())
                        .authorizeHttpRequests(auth -> auth

                                //for  Request Without Authentication
                                .requestMatchers("/employees/add", "/welcome/**", "/login").permitAll()

                                //For admin Role
                                .requestMatchers("/employees/allemployees").hasRole("ADMIN")

                                //For All Request which need Authentication
                                .anyRequest().authenticated()
                        )
                        //For Basic Auth we have to enable this
                        .httpBasic(Customizer.withDefaults()); 

                return http.build();
            }
        }


