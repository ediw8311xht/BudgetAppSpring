package com.maxballard.java.budgetapp.dto;
import com.maxballard.java.budgetapp.model.*;

import jakarta.validation.constraints.*;

public record BudgetLineDto(
    String category,
    @NotBlank String name,
    Double amount
) {
    public BudgetLineDto( String category, String name   )  { this(category, name, 0.0);    }
    public BudgetLineDto( String name,     Double amount )  { this("default",   name, amount); }
    public BudgetLineDto( BudgetLine line )                 { this(line.getCategory(), line.getName(), line.getAmount()); }

    public static BudgetLineDto fromEntity(BudgetLine line) { return new BudgetLineDto(line); }
};
