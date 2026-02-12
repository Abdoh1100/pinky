package com.mvc.pinky.controller;

import com.mvc.pinky.model.Item;
import com.mvc.pinky.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ItemController {

    @Autowired
    private ItemService itemService;
    @GetMapping("/items")
    public ResponseEntity<List<Item>> getAllItems(){

        return new ResponseEntity<>(itemService.getAllItems(), HttpStatus.OK);
    }
    @GetMapping("/item/{id}")
    public ResponseEntity<Item> getItemById(@PathVariable int id){
        Item i = itemService.getItemById(id);
        if(i!=null)
            return new ResponseEntity<>(i,HttpStatus.OK);
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
