package com.maxballard.java.budgetapp.controller; // {{{
import  com.maxballard.java.budgetapp.dto.*;
import  com.maxballard.java.budgetapp.model.*;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
// import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.context.request.WebRequest;
import com.maxballard.java.budgetapp.model.UserService;
import org.springframework.security.authentication.AuthenticationManager;
import com.maxballard.java.budgetapp.model.User;
// import java.util.ArrayList;
// import com.sun.tools.javac.util.List;
import java.util.List;
import java.util.Optional;
import org.springframework.web.servlet.ModelAndView;
import jakarta.validation.Valid;
import java.security.Principal;
import org.springframework.ui.ModelMap;
import org.springframework.security.core.context.*;
import org.springframework.security.core.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import com.maxballard.java.budgetapp.model.BudgetRepository;
import org.springframework.validation.BindingResult;
import java.util.Collections;
import jakarta.transaction.Transactional;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
// }}}

@Controller // {{{
@RequestMapping("/budget")
public class BudgetController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final BudgetRepository budgetRepository;

    public BudgetController(UserService userService, AuthenticationManager authenticationManager, BudgetRepository budgetRepository) {
        this.userService           = userService;
        this.authenticationManager = authenticationManager;
        this.budgetRepository      = budgetRepository;
    } // }}}

    @GetMapping("/view")
    public ModelAndView view(
        @RequestParam("username")   String username,
        @RequestParam("budgetName") String budgetName,
        Model model
    ) {
        Optional<Budget> budget = this.budgetRepository.findByUserUsernameAndName(username, budgetName);
        if (budget.isEmpty()) return new ModelAndView("redirect:/404");
        else return new ModelAndView("budget/view", "budgetDto", new BudgetDto(budget.get()));
    }

    @GetMapping("/edit") public String edit() { return "budget/edit"; }



    /* very repetitive because i have no time */
    @Transactional
    @PostMapping("removeLine")
    public ModelAndView removeLine(
        @RequestParam("budgetName") String budgetName,
        @BindParam BudgetLine budgetLine,
        Principal p,
        RedirectAttributes redirectAttributes
    ) {
        Optional<Budget> budgetTest = budgetRepository.findByUserUsernameAndName(p.getName(), budgetName);

        if (budgetTest.isEmpty()) { throw new ResponseStatusException(HttpStatus.NOT_FOUND, "budget not found");  }


        redirectAttributes.addAttribute("username",     p.getName());
        redirectAttributes.addAttribute("budgetName",   budgetName);

        Budget budget = budgetTest.get();
        budget.removeItem(budgetLine);
        budgetRepository.save(budget);
        return new ModelAndView("redirect:/budget/view");
    }

    @Transactional
    @PostMapping("newLine")
    public ModelAndView addLine(
        @RequestParam("budgetName") String budgetName,
        @BindParam BudgetLine budgetLine,
        Principal p,
        RedirectAttributes redirectAttributes
    ) {
        Optional<Budget> budgetTest = budgetRepository.findByUserUsernameAndName(p.getName(), budgetName);

        if (budgetTest.isEmpty()) { throw new ResponseStatusException(HttpStatus.NOT_FOUND, "budget not found");  }


        redirectAttributes.addAttribute("username",     p.getName());
        redirectAttributes.addAttribute("budgetName",   budgetName);

        Budget budget = budgetTest.get();
        budget.addItem(budgetLine);
        budgetRepository.save(budget);
        return new ModelAndView("redirect:/budget/view");
    }

    @Transactional
    @PostMapping("/new")
    public ModelAndView add(
        @RequestParam("name") String budgetName,
        Principal p,
        RedirectAttributes redirectAttributes
    ) {
        redirectAttributes.addAttribute("username", p.getName());
        redirectAttributes.addAttribute("budgetName",     budgetName);

        if (!budgetRepository.existsByUserUsernameAndName(p.getName(), budgetName)) {
            User user        = userService.findByUsername(p.getName()).get();
            Budget newBudget = new Budget();
            newBudget.setName(budgetName);
            user.addItem(newBudget); // sets user
            budgetRepository.save(newBudget);
            userService.save(user);
        }
        return new ModelAndView("redirect:/budget/view");
    }

    // @PostMapping("/new
}
