package service;

import static util.CurrentUser.getUser;
import static util.Utils.*;

import db.Database;
import entity.Check;

import entity.Rooms;
import enums.CheckStatus;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;


public class AdminService {

    public void servise(){
        while (true) {
            switch (getInt("""
                     0.Exit 
                     1.Check rooms
                     2.Reserve room
                     3.Show active bookings
                     4.History
                     5.Cancel reserve
                     
                    """)) {
                case 0->{
                    return;
                }case 1->{
                    checkRooms();
                }case 2->{
                    reserveRoom();
                }case 3->{
                    showActiveBooking();
                }case 4->{
                    showHistory();
                }case 5->{
                    cancelReserve();
                }

            }
        }
    }
   Database database = Database.getInstance();




    public  void checkRooms() {
        int floor = getInt("Enter floor");
        if (floor < 0 || floor > 10) {
            System.out.println("Wrong choice");
        }
        int room = getInt("Enter room");
        if (database.hotel.getRoomsInFloor(floor) < room || room < 0) {
            System.out.println("Wrong choice");
        }
        Check check = new Check(getUser(),floor, room, database.hotel.getRoom(floor,room).getFrom(), database.hotel.getRoom(floor,room).getTo());
        if(check.getCheckStatus()== CheckStatus.INACTIVE){
            System.out.println("This room is INACTIVE in this time! ");
        }if (check.getCheckStatus()== CheckStatus.ACTIVE) {
            System.out.println("This room is ACTIVE, booked by user "+check.getUser()+" from "+check.getFrom()+" to "+check.getTo());
        }if(check.getCheckStatus()==CheckStatus.CANCELED){
            System.out.println("Booking for this room is CANCELLED");
        }
    }

    public void reserveRoom() {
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
                        database.users.get(0).setBalance(database.users.get(0).getBalance() + amount);
                        database.checks.add(check);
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
        }


    }

    public void showActiveBooking() {

    }

    public void showHistory() {

        }


    public void cancelReserve() {}

    static AdminService adminService ;
    private AdminService() {}

    public static AdminService getInstance() {
        if(adminService == null){
            adminService = new AdminService();
        }
        return adminService;
    }


    public static void topUp() {
        double enterAmount = getDouble("Enter amount");
        if (enterAmount < 0) {
            System.out.println("wrong amount");
            return;
        }
        getUser().setBalance(enterAmount + getUser().getBalance());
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
}





