package service;

import Enum.Status;
import db.Database;
import entity.Rooms;

import java.time.LocalDate;
import java.util.TimerTask;

import static util.CurrentUser.getUser;
import static util.Utils.getInt;
import static util.Utils.getString;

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
                }
                case 3 -> {
                }
                case 4 -> {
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
            LocalDate from = LocalDate.parse(getString("Enter from date , yyyy-MM-dd"));
            LocalDate to = LocalDate.parse(getString("Enter to date , yyyy-MM-dd"));

            if (room.getFrom().isBefore(from) && room.getFrom().isBefore(to) ||
                    room.getTo().isAfter(from) && room.getTo().isAfter(to)) {
                room.setFrom(from);
                room.setTo(to);
                room.setStatus(Status.RESERVED);

                System.out.println("Reversed");
            }else{
                System.out.println("This room is reserved from "+room.getFrom()+" to: "+room.getTo());
            }

        }
    }

    public void cancelBooking() {
    }

    public void showActiveBooking() {
    }

    public void showHistory() {
        for (String s : getUser().getHistory()) {
            System.out.println(s);
        }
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