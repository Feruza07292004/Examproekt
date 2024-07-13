package service;

import db.Database;
import entity.Check;
import entity.Rooms;

import java.time.LocalDate;

import  enums.CheckStatus;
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
                    bookRoom();
                }
                case 3 -> {
                    cancelBooking();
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
        boolean checkCheck = true;
        Rooms room = checkRoom();
        if (room != null) {
            LocalDate from = LocalDate.parse(getString("Enter from date , yyyy-MM-dd"));
            LocalDate to = LocalDate.parse(getString("Enter to date , yyyy-MM-dd"));
            if (!from.isBefore(to)) {
                System.out.println("Incorrect date");
                return;
            }
            for (Check check : database.checks) {
                if(check.getFloor() == room.getFloor() && check.getRoom() == room.getRoom()){
                    if((from.isAfter(check.getFrom()) || from.isAfter(check.getTo())) && (to.isBefore(check.getTo()) || to.isBefore(check.getFrom()))){
                        checkCheck = false;
                        break;
                    }
                }
            }
            if (checkCheck) {
                Check check = new Check(getUser(), room.getFloor(), room.getRoom(), from, to);
                getUser().setHistoy(check);
                database.checks.add(check);
            } else {
                System.out.println("The room is booked");
            }
        }
    }

    public void cancelBooking() {
        for (Check check : getUser().getHistory()) {
            System.out.println(check);
        }
        String s = getString("Enter id");
        for (Check check : getUser().getHistory()) {
            if(s.equals(check.getId())){
                if (check.getCheckStatus() != CheckStatus.CANCELED) {
                    System.out.println("Canceled");
                    check.setCheckStatus(CheckStatus.CANCELED);
                }
            }
        }

    }

    public void showActiveBooking() {
    }

    public void showHistory() {
        for (Check s : getUser().getHistory()) {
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