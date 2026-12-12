package com.imac.robodog.repository;

import com.imac.robodog.model.Robodog;
import com.imac.robodog.model.Breed;
import com.imac.robodog.service.DogCreator;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class DogStorage {

    private final List<Robodog> roboDogs = new ArrayList<>();
    private final DogCreator dogCreator = new DogCreator();

    public void addDog(Robodog robodog) {
        roboDogs.add(robodog);

    }

    public void addRandomDog() {
        addDog(dogCreator.createRandomDog());
    }

    public List<Robodog> getAllRoboDogs() {
        return roboDogs;
    }

    public void updateDog(String name, int age, Breed breed) {
        for (Robodog robodog : roboDogs) {
            if (robodog.getName().equals(name)) {

                robodog.setAge(age);
                robodog.setBreed(breed);
                return;
            }
        }
    }

    public Robodog createRandomDog() {
        return dogCreator.createRandomDog();
    }


}


