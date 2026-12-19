package com.maxballard.java.budgetapp.dto;
import com.maxballard.java.budgetapp.model.*;
import jakarta.validation.constraints.*;

public record NewUserDto(
        String username, 
        String password
) {
    public NewUserDto() { this(null, null); }
}
