package entity;

import java.util.ArrayList;
import java.util.UUID;

public class User {
    private final String id = UUID.randomUUID().toString();
    private String email;
    private String username;
    private String password;
    private double balance;
    private ArrayList<Check> history = new ArrayList<>();


    public User(String email, String username, String password,double balance) {
        this.email = email;
        this.username = username;
        this.password = password;
        this.balance = 0;
    }
    public User(String email, String username, String password) {
        this.email = email;
        this.username = username;
        this.password = password;
        this.balance = 50;
    }

    public User() {
    }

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

    public ArrayList<Check> getHistory() {
        return history;
    }

    public void setHistoy(Check check) {
        this.history.add(check);
    }


    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", email='" + email + '\'' +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", balance=" + balance +
                '}';
    }
}
