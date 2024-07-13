package service;

import Enum.Status;
import db.Database;
import entity.Rooms;
import entity.User;
import static util.CurrentUser.*;
import static util.Utils.*;

public class UserService {
    Database database = Database.getInstance();

    public void service() {
        while (true) {
            switch (getInt("""

                    0. Exit
                    1. Check room
                    2. Book room
                    3. Cancel book
                    4. Show active booking
                    5. History
                    6. Balance
                    """)) {
                case 0 -> {
                    return;
                }
                case 1 -> {
                    checkRoom();
                }
                case 2 -> {
                    bookRoom();
                }
                case 3 -> {
                    cancelBooking();

                }
                case 4 -> {
                    showActiveBooking();
                }
                case 5 -> {
                    showHistory();
                }
                case 6 -> {
                    showBalance();
                }
            }
        }
    }

    public Rooms checkRoom() {
        int floor = getInt("Enter floor");
        if (floor < 0 || floor > 10) {
            System.out.println("Wrong choice");
            return null;
        }
        int room = getInt("Enter room");
        if (database.hotel.getRoomsInFloor(floor) < room || room < 0) {
            System.out.println("Wrong choice");
            return null;
        }
        Rooms hotelRoom = database.hotel.getRoom(floor, room);
        System.out.println(hotelRoom);
        return hotelRoom;
    }

    public void bookRoom() {
        Rooms room = checkRoom();
        if (room != null) {
            if (room.getStatus() == Status.RESERVED) {
                System.out.println("Room is reserved");
                return;
            }
            String from = getString("Enter from date");
            String to = getString("Enter to date");

        }
    }

    public void cancelBooking() {

    }

    public void showActiveBooking() {
    }

    public void showHistory() {
        User currentUser = getUser();
        if (currentUser != null) {
            System.out.println(currentUser.getHistory());
        } else {
            System.out.println("User not found");
        }

        if (currentUser.getHistory().isEmpty()) {
            System.out.println("No history found");
        }
    }

    public void showBalance() {
        while (true) {
            switch (getInt("""

                    0. Exit
                    1. Show balance
                    2. Deposite
                    """)) {
                case 0 -> {
                    return;
                }
                case 1 -> {
                    System.out.println("Balance: " + getUser().getBalance());
                }
                case 2 -> {
                    double enterAmount = getInt("Enter amount");
                    if (enterAmount < 0) {
                        System.out.println("wrong amount");
                        return;
                    }
                    getUser().setBalance(enterAmount);
                }
            }

        }
    }

}