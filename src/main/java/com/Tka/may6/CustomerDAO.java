package com.Tka.may6;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CustomerDAO {

    Connection con = DBConfig.getConnection();

    // CREATE
    public void addCustomer(Customer c) {
        try {
            String sql = "INSERT INTO customer VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, c.getId());
            ps.setString(2, c.getName());
            ps.setInt(3, c.getAge());
            ps.setString(4, c.getEmail());
            ps.setDouble(5, c.getBalance());

            ps.executeUpdate();
            System.out.println("Customer Added....");
        } catch (Exception e) {
            System.out.println("Insert Error: " + e.getMessage());
        }
    }

    // READ ALL
    public void getAllCustomers() {
        try {
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM customer");

            while (rs.next()) {
                System.out.println(
                    rs.getInt(1) + " " +
                    rs.getString(2) + " " +
                    rs.getInt(3) + " " +
                    rs.getString(4) + " " +
                    rs.getDouble(5)
                );
            }
        } catch (Exception e) {
            System.out.println("Fetch Error: " + e.getMessage());
        }
    }

    // UPDATE BALANCE
    public void updateBalance(int cid, double balance) {
        try {
            String sql = "UPDATE customer SET balance=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, balance);
            ps.setInt(2, cid);
            ps.executeUpdate();
            System.out.println("Updated balance.....");
        } catch (Exception e) {
            System.out.println("Update Error: " + e.getMessage());
        }
    }

    // DELETE
    public void deleteCustomer(int cid) {
        try {
            String sql = "DELETE FROM customer WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, cid);
            ps.executeUpdate();
            System.out.println("Deleted.....");
        } catch (Exception e) {
            System.out.println("Delete Error: " + e.getMessage());
        }
    }

    // GET ONE
    public Customer getCustomer(int cid) {
        Customer c = null;
        try {
            String sql = "SELECT * FROM customer WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, cid);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                c = new Customer(
                    rs.getInt(1),
                    rs.getString(2),
                    rs.getInt(3),
                    rs.getString(4),
                    rs.getDouble(5)
                );
            }
        } catch (Exception e) {
            System.out.println("Get Error: " + e.getMessage());
        }
        return c;
    }
}