package com.example.demo.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Guest;
import com.example.demo.repository.GuestRepository;

@RestController
@RequestMapping("/guest")
public class GuestController {

    @Autowired
    private GuestRepository repo;

    // addGuest()
    @PostMapping("/add")
    public Guest addGuest(@RequestBody Guest guest) {
        return repo.save(guest);
    }

    // showDetails()
    @GetMapping("/get/{id}")
    public Guest getGuest(@PathVariable int id) {
        return repo.findById(id).orElse(null);
    }
}
