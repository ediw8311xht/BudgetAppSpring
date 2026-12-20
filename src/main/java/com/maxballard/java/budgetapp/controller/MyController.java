package com.maxballard.java.budgetapp.controller; // {{{
import  com.maxballard.java.budgetapp.dto.*;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
// import org.springframework.web.servlet.ModelAndView;
import com.maxballard.java.budgetapp.model.*;
import org.springframework.security.authentication.AuthenticationManager;
// import java.util.ArrayList;
// import com.sun.tools.javac.util.List;
import org.springframework.web.servlet.ModelAndView;
import java.security.Principal;
// import org.springframework.ui.Model;
// import java.util.List;
// import com.maxballard.java.budgetapp.model.User;
// import org.springframework.web.context.request.WebRequest;
// import jakarta.validation.Valid;
// import org.springframework.ui.ModelMap;
// import org.springframework.security.core.context.*;
// import org.springframework.security.core.*;
// import org.springframework.security.core.annotation.AuthenticationPrincipal;
// import org.springframework.security.core.userdetails.UserDetails;
import jakarta.servlet.http.HttpServletRequest;
import java.util.Optional;
// }}}
@Controller
public class MyController {
    private final UserService userService; // {{{
    private final AuthenticationManager authenticationManager;
    private final BudgetRepository budgetRepository;
    public MyController( 
        UserService           userService,
        AuthenticationManager authenticationManager,
        BudgetRepository      budgetRepository
    ) {
        this.userService           = userService;
        this.authenticationManager = authenticationManager;
        this.budgetRepository      = budgetRepository;
    } // }}}
    @GetMapping("/")        public String home()        { return "index"; }
    @GetMapping("/login")   public String user()        { return "login"; }
    @GetMapping("/404")     public String error404()    { return "404";   }

    @GetMapping("/profile")
    public ModelAndView profile(@RequestParam("username") String username, Principal p) {
        Optional<User> user = this.userService.findByUsername(username);
        System.out.println(user);
        System.out.println(username);
        return user.isEmpty()
            ? new ModelAndView("redirect:/404")
            : new ModelAndView( "profile", "userProfileDto", new UserProfileDto(user.get(), p));

    }

    /* ---------- REGISTER ---------- */
    @GetMapping("/register")
    public ModelAndView register(Principal p) {
        // Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (p != null ) return new ModelAndView("redirect:/");
        else            return new ModelAndView("register", "userDto", new NewUserDto());
    }
    @PostMapping("/register")
    public ModelAndView register(@ModelAttribute("userDto") NewUserDto user) {
        System.out.println(user.toString());
        if (userService.registerUser(user)) return new ModelAndView("redirect:/login");
        else                                return new ModelAndView("redirect:/register");
    }

}
