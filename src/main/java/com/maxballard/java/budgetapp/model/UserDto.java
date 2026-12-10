package com.maxballard.java.budgetapp.model;
import jakarta.validation.constraints.*;

public class UserDto {

    @NotNull
    @Size(min = 4, max = 20)
    private String username;

    @NotNull
    @Size(min = 4, max = 20)
    private String password;

    public UserDto() {}

    public String getPassword()                { return this.password; }
    public void   setPassword(String password) { this.password = password; }
    public String getUsername()                { return this.username; }
    public void   setUsername(String username) { this.username = username; }

    @Override
    public String toString() { return this.username; }
}
