package com.mvc.pinky.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ItemController {

    @GetMapping("/items")
    public String getAllItems(){

        return "All Items";
    }
}
