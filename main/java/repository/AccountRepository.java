package repository;

import db.DBConnection;
import entities.Account;
import entities.Customer;
import entities.Seller;

import java.sql.*;

public class AccountRepository {

    // ================= SIGN UP CUSTOMER =================
    public void signUpCustomer(Customer c) throws Exception {
        String sql = "INSERT INTO accounts (name, password, phone, address, role) VALUES (?, ?, ?, ?, 'CUSTOMER')";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getName());
            ps.setString(2, c.getPassword());
            ps.setString(3, c.getPhone());
            ps.setString(4, c.getAddress());

            ps.executeUpdate();
        }
    }

    // ================= SIGN UP SELLER =================
    public void signUpSeller(Seller s) throws Exception {
        String sql = "INSERT INTO accounts (name, password, role) VALUES (?, ?, 'SELLER')";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, s.getName());
            ps.setString(2, s.getPassword());

            ps.executeUpdate();
        }
    }

    // ================= LOGIN =================
    public Account login(String name, String password) throws Exception {

        String sql = "SELECT * FROM accounts WHERE name = ? AND password = ? LIMIT 1";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    throw new Exception("Incorrect name or password.");
                }

                String role = rs.getString("role");

                if (role.equals("CUSTOMER")) {
                    return new Customer(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("password"),
                            rs.getString("phone"),
                            rs.getString("address")
                    );
                }

                if (role.equals("SELLER")) {
                    return new Seller(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("password")
                    );
                }

                throw new Exception("Unknown role.");
            }
        }

    }

    public void addAccount(Customer customer) {
    }
}