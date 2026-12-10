package com.maxballard.java.budgetapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.context.request.WebRequest;
import java.util.ArrayList;
// import com.sun.tools.javac.util.List;
import java.util.List;

@Controller
public class MyController {

    @GetMapping("/")
    public String home(Model model) {
        return "index";
    }

    @GetMapping("/user/")
    public String user(Model model) {
        return "index";
    }

    @GetMapping("/user/register")
    public String register(WebRequest we, Model model) {
        return "index";
    }

}
