package com.Tka.may6;

public class CustomerController {

    CustomerService service = new CustomerService();

    public void add(int cid, String name, int age, String email, double balance) {
        service.addCustomer(cid, name, age, email, balance);
    }

    public void deposit(int cid, double amount) {
        service.deposit(cid, amount);
    }

    public void withdraw(int cid, double amount) {
        service.withdraw(cid, amount);
    }

    public void display() {
        service.displayAll();
    }

    public void delete(int cid) {
        service.delete(cid);
    }
}