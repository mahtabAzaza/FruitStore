package repository;

import entities.Fruit;

import java.util.ArrayList;
import java.util.List;

public class MenuWrittingRepository {
    private List<Fruit> fruits = new ArrayList<>();



public void addFruit(Fruit fruit) {
    fruits.add(fruit);
}

public List<Fruit> getAllFruits() {
    return fruits;
}

}

