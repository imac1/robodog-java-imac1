package com.imac.robodog.service;

import com.imac.robodog.model.Breed;
import com.imac.robodog.model.Robodog;

import java.util.Random;

public class DogCreator {

    private final Random random = new Random();

    public Robodog createRandomDog() {
        Breed[] breeds = Breed.values();

        String[] names = {"Bonita", "Taba", "King", "Rex"};
        String name = names[random.nextInt(names.length)];
        int age = random.nextInt(16) + 1;
        Breed breed = breeds[random.nextInt(breeds.length)];

        return new Robodog(age, name, breed);


    }
}
