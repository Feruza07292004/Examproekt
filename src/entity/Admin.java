package entity;

import java.util.UUID;

public class Admin {
    private final String id = UUID.randomUUID().toString();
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

    public double getBalance() {
        return balance;
    }
}
