package com.maxballard.java.budgetapp;

// based on: spring-security-samples/servlet/java-configuration/hello-mvc-security/src/main/java/example/SecurityConfiguration.java

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.LogoutConfigurer;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.config.annotation.web.configurers.LogoutConfigurer;
import org.springframework.security.web.util.matcher.*;
import org.springframework.security.config.Customizer;

import static org.springframework.security.config.Customizer.withDefaults;

// https://stackoverflow.com/questions/49847791/java-spring-security-user-withdefaultpasswordencoder-is-deprecated
// pasword encoder
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) {
        http
        .authorizeHttpRequests( (requests) -> requests
                                .requestMatchers("/favicon.ico", "/", "/home", "/WEB-INF/jsp/**").permitAll()
                                .requestMatchers("/login", "/register").anonymous()
                                .anyRequest().authenticated()
                              )
        .formLogin( Customizer.withDefaults())
        .logout(LogoutConfigurer::permitAll);
        return http.build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    UserDetailsService userDetailsService(PasswordEncoder encoder) {
        String password = encoder.encode("password");
        // deafult user
        UserDetails user = User.withUsername("user").password(password).roles("USER").build();
        return new InMemoryUserDetailsManager(user);
    }
    //    @Bean
    //    public PasswordEncoder passwordEncoder() {
    //        return new BCryptPasswordEncoder();
    //    }
    //
    //    @Bean
    // public UserDetailsService userDetailsService() {
    //        UserDetails user =
    //            User.builder()
    //            .username("user")
    //            .password(passwordEncoder().encode("password"))
    //            .roles("USER")
    //            .build();
    //        return new InMemoryUserDetailsManager(user);
    // }
}
