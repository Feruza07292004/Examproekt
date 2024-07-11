package Entity;

import Service.UserEnum;

public class User {

    private String username ;
    private String password;
    private double balance = 50;


    public User(String name, String password) {
        this.username = name;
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
}




