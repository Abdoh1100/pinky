package com.mvc.pinky.controller;

import com.mvc.pinky.model.Item;
import com.mvc.pinky.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ItemController {

    @Autowired
    private ItemService itemService;
    @GetMapping("/items")
    public List<Item> getAllItems(){

        return itemService.getAllItems();
    }
}
