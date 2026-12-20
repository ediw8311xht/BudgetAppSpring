package com.maxballard.java.budgetapp.dto;
import com.maxballard.java.budgetapp.model.*;
import jakarta.validation.constraints.*;
import java.util.List;
import java.util.Collections;
import java.util.HashMap;
import java.util.stream.*;

public record BudgetDto(
    @NotBlank String user,
    @NotBlank String name,
    List<BudgetLineDto> items
) {
    public BudgetDto(String user, String name) { this(user, name, Collections.emptyList()); }
    public BudgetDto(Budget budget) {
        this( budget.getUser().getUsername(),
              budget.getName(),
              budget.getItems()
                .stream().map(BudgetLineDto::new)
                .collect(Collectors.toList())
            );
    }

    public static BudgetDto fromEntity(Budget budget) { return new BudgetDto(budget); }

    public HashMap<String, Double> totalByCategory() {
        HashMap<String, Double> totals = new HashMap<String, Double>();
        for (BudgetLineDto i : this.items) {
            totals.merge(i.category(), i.amount(), (k, v) -> v + i.amount());
        }
        return totals;
    }

    public Double getTotal() {
        double val = 0;
        for (BudgetLineDto i : this.items) val += i.amount();
        return val;
    }
}
