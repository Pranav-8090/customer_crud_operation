package com.Tka.may6;



import java.sql.Connection;
import java.sql.DriverManager;

public class DBConfig {

    public static Connection getConnection() {
        Connection con = null;
        try {
            String url = "jdbc:mysql://localhost:3306/bank_db";
            String user = "root";
            String pass = "@saundarya9042";

            con = DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            System.out.println("DB Connection Error: " + e.getMessage());
        }
        return con;
    }
}