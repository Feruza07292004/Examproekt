package entity;

import java.util.ArrayList;
import java.util.UUID;


public class User {
    private final String id = UUID.randomUUID().toString();
    private String email;
    private String username ;
    private String password;
    private double balance = 50;
    private ArrayList<String> history = new ArrayList<>();

    public User(String email, String username, String password) {
        this.email = email;
        this.username = username;
        this.password = password;
    }

    public User() {}

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public ArrayList<String> getHistory() {
        return history;
    }

    public void setHistoy(String history) {
        this.history.add(history);
    }

    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }
}




