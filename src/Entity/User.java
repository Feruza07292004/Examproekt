package Entity;

import java.util.ArrayList;

public class User {
    private String username ;
    private String password;
    private double balance = 50;
    private ArrayList<String> history = new ArrayList<>();

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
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
}
