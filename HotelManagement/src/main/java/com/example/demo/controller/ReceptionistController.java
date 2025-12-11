package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Receptionist;
import com.example.demo.repository.ReceptionistRepository;

@RestController
@RequestMapping("/receptionist")
public class ReceptionistController {

    @Autowired
    private ReceptionistRepository repo;

    // addRecord()
    @PostMapping("/add")
    public Receptionist addReceptionist(@RequestBody Receptionist rec) {
        return repo.save(rec);
    }

    // generateBill()
    @GetMapping("/get/{id}")
    public Receptionist getReceptionist(@PathVariable int id) {
        return repo.findById(id).orElse(null);
    }
}