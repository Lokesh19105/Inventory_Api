package com.example.inventoryapi.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.example.inventoryapi.model.Invent;
import com.example.inventoryapi.repository.InventRepository;
//the request mapping is the path of the proj created
@RestController
@RequestMapping("/api/products")

public class InventController {

    private final InventRepository repository;

    public InventController(InventRepository repository) {
        this.repository = repository;
    }

    // CREATE
    @PostMapping("/add")
    public Invent create(@RequestBody Invent invent) {

        System.out.println(invent.getName());
        System.out.println(invent.getCategory());
        System.out.println(invent.getQuantity());
        System.out.println(invent.getPrice());

        return repository.save(invent);
    }


    // READ ALL
    @GetMapping("/list")
    public List<Invent> getAll() {

        return repository.findAll();
    }


    // READ BY ID
    @GetMapping("/{id}")
    public Invent getById(@PathVariable Integer id) {

        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }


    // UPDATE
    @PutMapping("/{id}")
    public Invent update(@PathVariable Integer id,
                         @RequestBody Invent updatedInvent) {

        Invent invent = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        invent.setName(updatedInvent.getName());
        invent.setCategory(updatedInvent.getCategory());
        invent.setQuantity(updatedInvent.getQuantity());
        invent.setPrice(updatedInvent.getPrice());

        return repository.save(invent);
    }


    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {

        repository.deleteById(id);

        return "Product deleted successfully";
    }

}