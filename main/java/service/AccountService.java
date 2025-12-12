package service;

import repository.AccountRepository;
import entities.Customer;

public class AccountService {
    private AccountRepository accountRep = new AccountRepository();


//    Account account = accountRep.login(name, pass);
//
//    if (!(account instanceof Customer)) {
//
//
//
//        throw new Exception("Not a customer account.");
//    }
//
//    Customer customer = (Customer) account;

    public void customerSignup(Customer customer) {
        accountRep.addAccount(customer);
        System.out.println("Customer " + customer.getName() + " signed up.");
    }

    public void sellerSignup(Customer seller) {
        accountRep.addAccount(seller);
        System.out.println("Seller " + seller.getName() + " signed up.");
    }
}