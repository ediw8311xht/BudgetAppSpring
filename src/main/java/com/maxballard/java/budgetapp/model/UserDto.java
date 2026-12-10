package com.maxballard.java.budgetapp.model;

public class UserDto {
    private String username;
    private String password;

    String getPassword()                { return this.password; }
    void   setPassword(String password) { this.password = password; }
    String getUsername()                { return this.username; }
    void   setUsername(String username) { this.username = username; }
}
