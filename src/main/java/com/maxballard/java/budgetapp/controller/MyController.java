package com.maxballard.java.budgetapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
// import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.context.request.WebRequest;
import com.maxballard.java.budgetapp.model.UserService;
import org.springframework.security.authentication.AuthenticationManager;
import com.maxballard.java.budgetapp.model.User;
import com.maxballard.java.budgetapp.model.UserDto;
// import java.util.ArrayList;
// import com.sun.tools.javac.util.List;
import java.util.List;
import org.springframework.web.servlet.ModelAndView;
import jakarta.validation.Valid;
import java.security.Principal;
import org.springframework.ui.ModelMap;
import org.springframework.security.core.context.*;
import org.springframework.security.core.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;

@Controller
public class MyController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    public MyController(UserService userService, AuthenticationManager authenticationManager) {
        this.userService           = userService;
        this.authenticationManager = authenticationManager;
    }
    // private UserRepository userRepository;
    @GetMapping("/")
    public String home() { return "index"; }

    @GetMapping("/login")
    public String user(Principal p) { return "login"; }

    // @GetMapping("/login")
    // public St login() {
    //     return new ModelAndView("redirect:/");
    // }

    /* ---------- REGISTER ---------- */
    @GetMapping("/register")
    public ModelAndView register(Principal p) {
        // Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (p != null ) {
            return new ModelAndView("redirect:/");
        }
        return new ModelAndView("register", "userdto", new UserDto());
    }




    /* ---------- POST MAPPINGS ---------- */
    // @PostMapping("/login")
    // public ModelAndView login(@ModelAttribute("userdto") UserDto user) {
    //     return new ModelAndView("redirect:/");
    // }

    @PostMapping("/register")
    public ModelAndView register(@ModelAttribute("userdto") UserDto user) {
        System.out.println(user.toString());
        if (userService.registerUser(user)) {
            return new ModelAndView("redirect:/login");
        } else {
            return new ModelAndView("redirect:/register");
        }
    }

    // @PostMapping("/loginStatus")
    // public String loginStatus(WebRequest we) {
    //     return "loginStatus";
    // }
    //
}
