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

    public static Database getInstance() {
        if (database == null) {
            database = new Database();
        }
        return database;
    }
}
