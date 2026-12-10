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
    public String home(Model model) {
        return "index";
    }

    @GetMapping("/login")
    public String user(WebRequest we, Model model) {
        return "login";
    }

    @GetMapping("/register")
    public String register(WebRequest we, Model model) {
        return "register";
    }

    @PostMapping("/register")
    public ModelAndView registerNewUser(UserDto user) {
        System.out.println(user.toString());
        if (userService.registerUser(user)) {
            return new ModelAndView("redirect:/login");
        } else {
            return new ModelAndView("redirect:/register");
        }
    }

    @PostMapping("/loginStatus")
    public String loginStatus(WebRequest we) {
        return "loginStatus";
    }

}
