package service;

import db.Database;
import entity.Rooms;
import entity.User;
import java.time.LocalDate;
import util.CurrentUser;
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
            LocalDate from = LocalDate.parse(getString("Enter from date , yyyy-MM-dd"));
            LocalDate to = LocalDate.parse(getString("Enter to date , yyyy-MM-dd"));

            if ((room.getTo() == null && room.getFrom() == null)
                    || (room.getFrom().isBefore(from) && room.getFrom().isBefore(to)) ||
                    (room.getTo().isAfter(from) && room.getTo().isAfter(to))) {
                room.setFrom(from);
                room.setTo(to);
                user.getRooms().add(room);
                user.getHistory().add(room);

                System.out.println("Reversed");
            } else {
                System.out.println("This room is reserved from " + room.getFrom() + " to: " + room.getTo());

            }

        }
    }

    public void cancelBooking() {
        User user = CurrentUser.getUser();
        System.out.println(user.getRooms());

        int floor = getInt("Enter floor");
        int roomNumber = getInt("Enter room number");

        Rooms roomToCancel = null;
        for (Rooms room : user.getRooms()) {
            if (room.getFloor() == floor && room.getRoom() == roomNumber) {
                roomToCancel = room;
                break;
            }
        }

        if (roomToCancel != null) {
            user.getRooms().remove(roomToCancel);
            System.out.println("Booking canceled");
            user.getHistory().add(roomToCancel);
        } else {
            System.out.println("No booking found for the given floor and room number");
        }
    }

    public void showActiveBooking() {
        System.out.println(getUser().getRooms());
    }

    public void showHistory() {
        System.out.println(getUser().getHistory());
    }

    public static void showBalance() {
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
                    getUser().setBalance(enterAmount + getUser().getBalance());
                }
            }

        }
    }
}