package service;

import db.Database;
import entity.Check;
import entity.Rooms;
import entity.User;
import enums.CheckStatus;

import java.time.DateTimeException;
import java.time.LocalDate;

import static util.CurrentUser.getUser;
import static util.Utils.getInt;
import static util.Utils.getString;


public class AdminService {

    Database database = Database.getInstance();

    public void service() {
        while (true) {
            switch (getInt("""
                     0.Exit 
                     1.Check rooms
                     2.Reserve room
                     3.Show active bookings
                     4.History
                     5.Cancel reserve
                     6.Balance
                     
                    """)) {
                case 0 -> {
                    return;
                }
                case 1 -> {
                    Rooms room = checkRooms();
                    for (Check check : database.checks) {
                        if (check.getFloor() == room.getFloor() && check.getRoom() == room.getRoom()) {
                            System.out.println(check);
                        }
                    }
                }
                case 2 -> {
                    reserveRoom();
                }
                case 3 -> {
                    showActiveBooking();
                }
                case 4 -> {
                    showHistoryLoop:
                    while (true) {
                        switch (getInt("""
                                0.Exit 
                                1.All
                                2.By user 
                                3.Between data
                                """)) {
                            case 0 -> {
                                break showHistoryLoop;
                            }
                            case 1 -> {
                                showAllHistory();
                            }
                            case 2 -> {
                                showByUserHistory();
                            }
                            case 3 -> {
                                showHistoryBetweenData();
                            }
                        }
                    }

                }
                case 5 -> {
                    cancelReserve();
                }
                case 6 -> {
                    System.out.println("Balance: " + getUser().getBalance());
                }

            }
        }
    }

    public Rooms checkRooms() {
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

    public void reserveRoom() {
        boolean checkCheck = true;
        Rooms room = checkRooms();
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
                    Check check = new Check(getUser(), room.getFloor(), room.getRoom(), from, to);
                    getUser().setHistoy(check);
                    database.checks.add(check);
                    System.out.println("Sucssesfully");
                } else {
                    System.out.println("The room is booked");
                }
            } catch (DateTimeException e) {
                System.out.println("Wrong date format");
            }
        }
    }

    public void showActiveBooking() {
        boolean checkUser = false;
        for (User user : database.users) {
            System.out.println(user.getEmail() + ", username: " + user.getUsername());
        }
        String name = getString("Enter username");
        for (User user : database.users) {
            if (user.getUsername().equals(name)) {
                for (Check check : user.getHistory()) {
                    if (check.getCheckStatus().equals(CheckStatus.ACTIVE))
                        System.out.println(check);
                }
                checkUser = true;
                break;
            }
        }
        if (!checkUser) {
            System.out.println("User not found");
        }

    }

    public void showAllHistory() {
        for (User user : database.users) {
            for (Check check : user.getHistory()) {
                System.out.println(check);
            }
        }
    }

    public void showByUserHistory() {
        boolean checkUser = false;
        for (User user : database.users) {
            System.out.println(user.getEmail() + ", username: " + user.getUsername());
        }
        String name = getString("Enter username");
        for (User user : database.users) {
            if (user.getUsername().equals(name)) {
                for (Check check : user.getHistory()) {
                    System.out.println(check);
                }
                checkUser = true;
                break;
            }
        }
        if (!checkUser) {
            System.out.println("User not found");
        }
    }

    public void showHistoryBetweenData() {
        boolean b = false;
        try {
            LocalDate from = LocalDate.parse(getString("Enter from date:   yyyy-MM-dd"));
            LocalDate to = LocalDate.parse(getString("Enter from date:   yyyy-MM-dd"));
            if (from.isAfter(to)) {
                System.out.println("Wrong date");
                return;
            }
            for (Check check : database.checks) {
                if ((check.getFrom().equals(from) || check.getTo().equals(to)) ||
                        (!check.getTo().isBefore(from) && !check.getFrom().isAfter(to))) {
                    System.out.println(check);
                    b = true;
                }
            }
            if (!b) {
                System.out.println("No bookings ");
            }
        } catch (DateTimeException e) {
            System.out.println("Wrong date format");
        }
    }


    public void cancelReserve() {
        if (database.users.getFirst().getHistory().isEmpty()) {
            System.out.println("There are no reservations yet");
            return;
        }
        for (Check check : getUser().getHistory()) {
            System.out.println(check);
        }
        String s = getString("Enter id");
        for (Check check : getUser().getHistory()) {
            if (s.equals(check.getId())) {
                if (check.getCheckStatus() == CheckStatus.ACTIVE) {
                    database.checks.remove(check);
                    System.out.println("Canceled");
                    check.setCheckStatus(CheckStatus.CANCELED);
                }
            }
        }

    }

    static AdminService adminService;

    private AdminService() {
    }

    public static AdminService getInstance() {
        if (adminService == null) {
            adminService = new AdminService();
        }
        return adminService;
    }
}





