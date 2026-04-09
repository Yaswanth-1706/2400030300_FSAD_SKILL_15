package com.klu.skill15.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @PostMapping("/add")
    public String add() {
        return "Admin added employee";
    }

    @DeleteMapping("/delete")
    public String delete() {
        return "Admin deleted employee";
    }
}