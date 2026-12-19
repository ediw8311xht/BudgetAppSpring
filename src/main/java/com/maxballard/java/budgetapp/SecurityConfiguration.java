package com.maxballard.java.budgetapp;

// based on: spring-security-samples/servlet/java-configuration/hello-mvc-security/src/main/java/example/SecurityConfiguration.java

import com.maxballard.java.budgetapp.model.MyUserDetailsService;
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
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;

import static org.springframework.security.config.Customizer.withDefaults;

// https://stackoverflow.com/questions/49847791/java-spring-security-user-withdefaultpasswordencoder-is-deprecated
// pasword encoder
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    private final MyUserDetailsService userDetailsService;

    public SecurityConfiguration(MyUserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) /* throws Exception */ {
        http
        // only temporary for testing (shouldn't use in production i know i know)
        .csrf((csrf) -> csrf.disable()) // TESTING ONLY
        .headers((headers) -> headers.frameOptions(frame -> frame.sameOrigin()))
        .authorizeHttpRequests( (requests) -> requests
                                // allowing any to access web-inf/jsp preventing issues with rendering/redirects
                                .requestMatchers("/h2-console/**").permitAll()
                                
                                .requestMatchers("/favicon.ico", "/", "/home", "/WEB-INF/jsp/**", "/profile").permitAll() // TESTING ONLY
                                // real rules
                                .requestMatchers("/login", "/register").anonymous()
                                .requestMatchers("/logout", "/new").authenticated()
                                .anyRequest().authenticated()
                              )
        // custom login page
        // .formLogin( (form) -> form
        //             .loginPage("/login")
        //             .permitAll())
        .formLogin(Customizer.withDefaults()) // for default spring provided login page
        .logout(LogoutConfigurer::permitAll)
        ;
        return http.build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) {
        return config.getAuthenticationManager();
    }

    @Bean
    public AuthenticationProvider authenticationProvider(PasswordEncoder passwordEncoder) {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);
        return provider;
    }

    // @Bean // {{{
    // UserDetailsService userDetailsService(PasswordEncoder encoder) {
    //     String password = encoder.encode("password");
    //     // deafult user
    //     UserDetails user = User.withUsername("user").password(password).roles("USER").build();
    //     return new InMemoryUserDetailsManager(user);
    // }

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
    // } // }}}
}
