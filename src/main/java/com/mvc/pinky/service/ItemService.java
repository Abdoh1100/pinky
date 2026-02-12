package com.mvc.pinky.service;

import com.mvc.pinky.model.Item;
import com.mvc.pinky.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {

    @Autowired
    private ItemRepository itemRepo;


    public List<Item> getAllItems() {
        return itemRepo.findAll();
    }

    public Item getItemById(int id) {
       return itemRepo.findById(id).orElse(null);
    }
}
