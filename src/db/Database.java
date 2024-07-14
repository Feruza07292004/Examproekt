package db;

import entity.Check;
import entity.Hotel;
import entity.User;
import service.AdminService;

import java.util.ArrayList;

public class Database {
    public ArrayList<User> users = new ArrayList<>();
    public ArrayList<Check> checks =  new ArrayList<>();
    public Hotel hotel = new Hotel();
    private static Database database;

    private Database() {
        users.add(new User("admin@gmail.com","admin","admin123",0));
        users.add(new User("user1@gmail.com","user1","user1"));
        users.add(new User("user2@gmail.com","user2","user2"));
        users.add(new User("user3@gmail.com","user3","user3"));

    }

    public static Database getInstance() {
        if (database == null) {
            database = new Database();
        }
        return database;
    }
}
