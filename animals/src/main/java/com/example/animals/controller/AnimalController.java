package com.example.animals.controller;

import com.example.animals.model.AnimalImage;
import com.example.animals.service.AnimalService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/animals")
public class AnimalController {

    private final AnimalService animalService;

    public AnimalController(AnimalService animalService) {
        this.animalService = animalService;
    }

    @GetMapping
    public List<AnimalImage> getAll() {
        return animalService.getAll();
    }

    @GetMapping("/fetch")
    public AnimalImage fetch() {
        return animalService.fetchAndSave();
    }
}