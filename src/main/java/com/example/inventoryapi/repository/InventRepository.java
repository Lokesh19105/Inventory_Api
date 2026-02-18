package com.example.inventoryapi.repository;

import com.example.inventoryapi.model.Invent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventRepository extends JpaRepository<Invent, Integer> {

}