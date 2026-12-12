package com.imac.robodog.controller;

import com.imac.robodog.model.Robodog;
import com.imac.robodog.repository.DogStorage;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dogs")
public class DogController {

    private final DogStorage dogStorage;

    public DogController(DogStorage dogStorage) {
        this.dogStorage = dogStorage;
    }

    @GetMapping
    public List<Robodog> getAllRoboDogs() {
        return dogStorage.getAllRoboDogs();
    }

    @GetMapping("/random")
    public Robodog getRandomDog() {
        return dogStorage.createRandomDog();
    }

    @PostMapping
    public void addDog(@RequestBody Robodog robodog) {
        dogStorage.addDog(robodog);
    }

    @PutMapping("/{name}")
    public void updateDog(
            @PathVariable("name") String name,
            @RequestBody Robodog robodog) {

        dogStorage.updateDog(
                name,
                robodog.getAge(),
                robodog.getBreed()
        );
    }
}