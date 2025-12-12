package repository;

import db.DBConnection;
import entities.Fruit;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MenuRepository {

    public List<Fruit> getAllFruits() throws Exception {
        List<Fruit> fruits = new ArrayList<>();

        String sql = "SELECT id, name, price, quantity, description FROM fruits";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Fruit f = new Fruit(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getInt("quantity"),
                        rs.getString("description")
                );
                fruits.add(f);
            }
        }

        return fruits;
    }
}