package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Receptionist;

public interface ReceptionistRepository extends JpaRepository<Receptionist, Integer> {
}