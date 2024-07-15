package service;

import db.Database;
import entity.Check;
import entity.Rooms;
import enums.CheckStatus;
import enums.RoomType;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.zip.DataFormatException;

import static util.CurrentUser.getUser;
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
                    Rooms room =  checkRoom();
                    for (Check check : database.checks) {
                        if(check.getFloor() == room.getFloor() && check.getRoom()==room.getRoom()){
                            System.out.println(check);
                        }
                    }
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
        if (!(floor > 0 && floor < 11)) {
            System.out.println("Wrong choice");
            return null;
        }
        int room = getInt("Enter room");
        if (!(room <= database.hotel.getRoomsInFloor(floor) && room > 0)) {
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
            try {
                LocalDate from = LocalDate.parse(getString("Enter from date , yyyy-MM-dd"));
                LocalDate to = LocalDate.parse(getString("Enter to date , yyyy-MM-dd"));

                if (!from.isBefore(to)) {
                    System.out.println("Incorrect date");
                    return;
                }
                for (Check check : database.checks) {
                    if (check.getFloor() == room.getFloor() && check.getRoom() == room.getRoom()) {
                        if (!(to.isBefore(check.getFrom()) || from.isAfter(check.getTo()))) {
                            checkCheck = false;
                            break;
                        }
                    }
                }
                if (checkCheck) {
                    long days = ChronoUnit.DAYS.between(from, to);
                    chechBalance:
                    while (true) {
                        double amount = days * room.getPrice();
                        if (amount <= getUser().getBalance()) {
                            Check check = new Check(getUser(), room.getFloor(), room.getRoom(), from, to);
                            getUser().setHistoy(check);
                            getUser().setBalance(getUser().getBalance() - amount);
                            database.users.getFirst().setBalance(database.users.getFirst().getBalance() + amount);
                            database.checks.add(check);
                            System.out.println("Sucssesfully booked");
                            break;
                        } else {
                            switch (getInt("""
                                    Not enough funds
                                    Do you want to top up your account?
                                    0. No
                                    1. Yes""")) {
                                case 0 -> {
                                    break chechBalance;
                                }
                                case 1 -> {
                                    System.out.println("Balance: " + getUser().getBalance() + ", total amount: " + amount);
                                    topUp();
                                }
                            }
                        }
                    }
                } else {
                    System.out.println("The room is booked");
                }
            }catch (DateTimeException e){
                System.out.println("Wrong date format");
            }
        }
    }

    public void cancelBooking() {
        for (Check check : getUser().getHistory()) {
            System.out.println(check);
        }
        String s = getString("Enter id");
        for (Check check : getUser().getHistory()) {
            if (s.equals(check.getId())) {
                if (check.getCheckStatus() == CheckStatus.ACTIVE) {
                    database.checks.remove(check);
                    long days = ChronoUnit.DAYS.between(check.getFrom(), check.getTo());
                    Rooms room = database.hotel.getRoom(check.getFloor(), check.getRoom());

                    double result = days * room.getPrice();

                    getUser().setBalance(getUser().getBalance() + result);
                    database.users.getFirst().setBalance(database.users.getFirst().getBalance() - result);

                    if (room.getType().equals(RoomType.STANDARD)) {
                        getUser().setBalance(getUser().getBalance() - result * 0.05);
                        database.users.getFirst().setBalance(database.users.getFirst().getBalance() + result * 0.05);
                    } else if (room.getType().equals(RoomType.DELUXE)) {
                        getUser().setBalance(getUser().getBalance() - result * 0.1);
                        database.users.getFirst().setBalance(database.users.getFirst().getBalance() + result * 0.1);
                    } else {
                        getUser().setBalance(getUser().getBalance() - result * 0.2);
                        database.users.getFirst().setBalance(database.users.getFirst().getBalance() + result * 0.2);
                    }
                    System.out.println("Canceled");
                    check.setCheckStatus(CheckStatus.CANCELED);
                }
            }
        }
    }

    public void showActiveBooking() {
        for (Check check : getUser().getHistory()) {
            if (check.getCheckStatus().equals(CheckStatus.ACTIVE))
                System.out.println(check);
        }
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
                    topUp();
                }
            }
        }
    }

    public static void topUp() {
        double enterAmount = getDouble("Enter amount");
        if (enterAmount <= 0) {
            System.out.println("wrong amount");
            return;
        }
        getUser().setBalance(enterAmount + getUser().getBalance());
    }

    static UserService userService;

    private UserService() {
    }

    public static UserService getInstance() {
        if (userService == null)
            userService = new UserService();
        return userService;
    }

}