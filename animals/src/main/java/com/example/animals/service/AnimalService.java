package com.example.animals.service;

import com.example.animals.model.AnimalImage;
import com.example.animals.repository.AnimalRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class AnimalService {

    private final AnimalRepository repository;
    private final RestTemplate restTemplate = new RestTemplate();

    public AnimalService(AnimalRepository repository) {
        this.repository = repository;
    }

    public String test() {
        return "Service works";
    }

    public AnimalImage fetchAndSave() {
        String url = "https://dog.ceo/api/breeds/image/random";
        Map response = restTemplate.getForObject(url, Map.class);
        String imageUrl = (String) response.get("message");

        AnimalImage image = new AnimalImage(imageUrl, "DOG");

        return repository.save(image);
    }

    public List<AnimalImage> getAll() {
        return repository.findAll();
    }
}
