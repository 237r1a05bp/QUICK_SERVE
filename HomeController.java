package com.quickserve.controller;

import com.quickserve.model.HelpSupport;
import com.quickserve.repository.HelpSupportRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    @Autowired
    private HelpSupportRepository helpSupportRepository;


    // Home Page
    @GetMapping("/")
    public String home(){
        return "index";
    }


    // Services Page
    @GetMapping("/services")
    public String services(){
        return "services";
    }


    // Support Page
    @GetMapping("/help")
    public String support(){
        return "support";
    }


    // Support Form Submit
    @PostMapping("/support")
    public String sendSupport(@RequestParam String name,
                              @RequestParam String email,
                              @RequestParam String message,
                              Model model){

        HelpSupport support = new HelpSupport();

        support.setName(name);
        support.setEmail(email);
        support.setMessage(message);

        helpSupportRepository.save(support);

        model.addAttribute("success","Message sent successfully!");

        return "support";
    }

}