package com.pharma.BatchInfo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class BatchDao {
    private static final String URL = "jdbc:mysql://localhost:3306/pharmaDB";
    private static final String USER = "root";
    private static final String PASSWORD = "Anusha@123";





    // 2. Add new batch details to BATCH_INFO table
    public boolean addDetails(BatchVO batch) {
        String query = "INSERT INTO BATCH_INFO (BATCH_CODE, MEDICINE_CODE, WEIGHT, PRICE, MEDICINE_TYPE_CODE, SHIPPING_CHARGE, CARE_LEVEL) " +
                "VALUES (?, ?, ?, ?, ?, ?,?)";
        try {
            // Register MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection
            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement ps = conn.prepareStatement(query)) {

                ps.setString(1, batch.getBatchCode());
                ps.setString(2, batch.getMedicineCode());
                ps.setInt(3, batch.getWeight());
                ps.setDouble(4, batch.getPrice());
                ps.setString(5, batch.getMedicineTypeCode());
                ps.setDouble(6, batch.getShippingCharge());
                ps.setString(7, batch.getCareLevel());

                return ps.executeUpdate() == 1;
            }

        } catch (ClassNotFoundException e) {
            System.err.println("JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("SQL error: " + e.getMessage());
        }

        return false;
    }
}