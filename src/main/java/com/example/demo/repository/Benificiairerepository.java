package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.entities.Benificiaire;

@Repository
public interface Benificiairerepository extends JpaRepository<Benificiaire, Long> {
}
