package com.maxballard.java.budgetapp.model;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.core.*;
import java.util.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
// import javax.persistence.Entity;

// https://docs.spring.io/spring-security/site/docs/current/api/org/springframework/security/core/userdetails/UserDetails.html
// @Entity
public class User implements UserDetails{
    private final String username;
    private final String password;
    private final String email;

    public User(String username, String password, String email) {
        this.username = username; this.password = password; this.email = email;
    }


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Arrays.asList(new SimpleGrantedAuthority("ROLE_USER"));
    }

    public String getUsername() { return this.username; }

    public String getPassword() { return this.password; }
    // @Override kkkkk
    // private ArrayList<
}
