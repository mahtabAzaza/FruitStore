package service;

import repository.MenuWrittingRepository;
import entities.Fruit;

public class MenuWritting {
    private MenuWrittingRepository menuWriteRep = new MenuWrittingRepository();

    public void addNewFruit(Fruit fruit) {
        menuWriteRep.addFruit(fruit);
        System.out.println(fruit.getName() + " added to menu.");
    }
}