package entity;

import java.util.UUID;

public class Admin {
    private final String id = UUID.randomUUID().toString();
    private final String email = "admin@gmail.com";
    private final String name = "admin";
    private final String password = "admin123";
    private double balance;

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public double getBalance() {
        return balance;
    }
}
