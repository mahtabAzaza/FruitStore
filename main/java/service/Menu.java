package service;

public class Menu {
    private int id;
    private String fruitName;
    private double price;
    private int quantity;
    private String description;

    public Menu() {}

    public Menu(int id, String fruitName, double price, int quantity, String description) {
        this.id = id;
        this.fruitName = fruitName;
        this.price = price;
        this.quantity = quantity;
        this.description = description;
    }

    // Method: reviewing all fruits
    public void reviewAllFruits() {

    }
}