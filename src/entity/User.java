package entity;

import java.util.ArrayList;
import java.util.UUID;

public class User {
    private final String id = UUID.randomUUID().toString();
    private String email;
    private String username;
    private String password;
    private double balance = 50;
    private ArrayList<Rooms> history = new ArrayList<>();
    private ArrayList<Rooms> rooms = new ArrayList<>();

    public User(String email, String username, String password) {
        this.email = email;
        this.username = username;
        this.password = password;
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

    public ArrayList<Rooms> getHistory() {
        return history;
    }

    public void setHistoy(Rooms history) {
        this.history.add(history);
    }

    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public void setHistory(ArrayList<Rooms> history) {
        this.history = history;
    }

    public ArrayList<Rooms> getRooms() {
        return rooms;
    }

    public void setRooms(ArrayList<Rooms> rooms) {
        this.rooms = rooms;
    }

}
