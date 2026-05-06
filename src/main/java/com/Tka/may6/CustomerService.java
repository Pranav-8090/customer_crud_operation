package com.Tka.may6;



public class CustomerService {

    CustomerDAO dao = new CustomerDAO();

    public void addCustomer(int cid, String name, int age, String email, double balance) {
        dao.addCustomer(new Customer(cid, name, age, email, balance));
    }

    public void deposit(int cid, double amount) {
        Customer c = dao.getCustomer(cid);
        if (c != null) {
            dao.updateBalance(cid, c.getBalance() + amount);
        }
    }

    public void withdraw(int cid, double amount) {
        Customer c = dao.getCustomer(cid);
        if (c != null && c.getBalance() >= amount) {
            dao.updateBalance(cid, c.getBalance() - amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    public void displayAll() {
        dao.getAllCustomers();
    }

    public void delete(int cid) {
        dao.deleteCustomer(cid);
    }
}