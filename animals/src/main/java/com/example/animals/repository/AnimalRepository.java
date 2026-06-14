package com.example.animals.repository;

import com.example.animals.model.AnimalImage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnimalRepository extends JpaRepository<AnimalImage, Long> {
}