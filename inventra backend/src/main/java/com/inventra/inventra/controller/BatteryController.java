package com.inventra.inventra.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.*;

import com.inventra.inventra.repository.BatteryRepository;
import com.inventra.inventra.model.Battery;

@RestController
@RequestMapping("/battery")
@CrossOrigin
public class BatteryController {

    @Autowired
    BatteryRepository repo;

    @GetMapping("/all")
    public List<Battery> all(){
        return repo.findAll();
    }

    @PostMapping("/add")
    public String add(@RequestBody Battery b){

        repo.save(b);
        return "Added";
    }

    @DeleteMapping("/delete/{id}")
    public void del(@PathVariable Long id){

        repo.deleteById(id);
    }
}