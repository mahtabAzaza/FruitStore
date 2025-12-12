

import repository.AccountRepository;
import repository.MenuRepository;
import repository.MenuWrittingRepository;

import entities.Customer;
import entities.Seller;
import entities.Fruit;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        AccountRepository accountRepo = new AccountRepository();
        MenuRepository menuRepo = new MenuRepository();
        MenuWrittingRepository menuWriteRepo = new MenuWrittingRepository();

        while (true) {

            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1) Customer Login");
            System.out.println("2) Seller Login");
            System.out.println("3) Sign up Customer");
            System.out.println("4) Sign up Seller");
            System.out.println("5) Exit");
            System.out.print("Choose: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Invalid number.");
                continue;
            }

            switch (choice) {
                case 1 -> customerLogin(accountRepo, menuRepo);
                case 2 -> sellerLogin(accountRepo, menuWriteRepo);
                case 3 -> signupCustomer(accountRepo);
                case 4 -> signupSeller(accountRepo);
                case 5 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    // ================= CUSTOMER LOGIN ===================
    private static void customerLogin(AccountRepository accountRepo, MenuRepository menuRepo) {
        System.out.println("\n--- CUSTOMER LOGIN ---");

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Password: ");
        String pass = scanner.nextLine();

        try {
            // login works for customer or seller
            var account = accountRepo.login(name, pass);

            if (!(account instanceof Customer))
                throw new Exception("Not a customer account.");

            System.out.println("✔ Login success!");

            // Customer only sees the menu (all fruits)
            showAllFruits(menuRepo);

        } catch (Exception e) {
            System.out.println("❌ Login failed: " + e.getMessage());
        }
    }


    // ================= SELLER LOGIN ===================
    private static void sellerLogin(AccountRepository accountRepo, MenuWrittingRepository menuWriteRepo) {
        System.out.println("\n--- SELLER LOGIN ---");

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Password: ");
        String pass = scanner.nextLine();

        try {
            var account = accountRepo.login(name, pass);

            if (!(account instanceof Seller))
                throw new Exception("Not a seller account.");

            System.out.println("✔ Login success!");

            // After login seller can add fruit
            addFruit(menuWriteRepo);

        } catch (Exception e) {
            System.out.println("❌ Login failed: " + e.getMessage());
        }
    }


    // ================= SIGN UP CUSTOMER ===================
    private static void signupCustomer(AccountRepository repo) {
        System.out.println("\n--- SIGN UP CUSTOMER ---");

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Password: ");
        String pass = scanner.nextLine();

        System.out.print("Phone: ");
        String phone = scanner.nextLine();

        System.out.print("Address: ");
        String address = scanner.nextLine();

        Customer c = new Customer(0, name, pass, phone, address);

        try {
            repo.signUpCustomer(c);
            System.out.println("✔ Customer created.");
        } catch (Exception e) {
            System.out.println("❌ Cannot create customer: " + e.getMessage());
        }
    }


    // ================= SIGN UP SELLER ===================
    private static void signupSeller(AccountRepository repo) {
        System.out.println("\n--- SIGN UP SELLER ---");

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Password: ");
        String pass = scanner.nextLine();

        Seller s = new Seller(0, name, pass);

        try {
            repo.signUpSeller(s);
            System.out.println("✔ Seller created.");
        } catch (Exception e) {
            System.out.println("❌ Cannot create seller: " + e.getMessage());
        }
    }


    // ================= SHOW ALL FRUITS ===================
    private static void showAllFruits(MenuRepository menuRepo) {
        System.out.println("\n--- ALL FRUITS ---");

        try {
            List<Fruit> fruits = menuRepo.getAllFruits();

            if (fruits.isEmpty()) {
                System.out.println("No fruits available.");
                return;
            }

            for (Fruit f : fruits) {
                System.out.println(
                        f.getId() + " | " +
                                f.getName() + " | " +
                                f.getPrice() + " | " +
                                f.getQuantity() + " | " +
                                f.getDescription()
                );
            }

        } catch (Exception e) {
            System.out.println("❌ Error loading fruits: " + e.getMessage());
        }
    }


    // ================= ADD FRUIT ===================
    private static void addFruit(MenuWrittingRepository repo) {
        System.out.println("\n--- ADD NEW FRUIT ---");

        System.out.print("Fruit Name: ");
        String name = scanner.nextLine();

        System.out.print("Price: ");
        double price = Double.parseDouble(scanner.nextLine());

        System.out.print("Quantity: ");
        int quantity = Integer.parseInt(scanner.nextLine());

        System.out.print("Description: ");
        String desc = scanner.nextLine();

        Fruit fruit = new Fruit(0, name, price, quantity, desc);

        try {
            repo.addFruit(fruit);
            System.out.println("✔ Fruit added.");
        } catch (Exception e) {
            System.out.println("❌ Could not add fruit: " + e.getMessage());
        }
    }
}