package service;

import db.Database;
import Enum.*;
import entity.User;
import util.CurrentUser;
import entity.Rooms;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

import static util.CurrentUser.getUser;
import static util.Utils.getInt;
import static util.Utils.getString;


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
        if(floor < 0 || floor > 10){
            System.out.println("Wrong choice");
        }
        int room = getInt("Enter room");
        if(database.hotel.getRoomsInFloor(floor) < room || room < 0) {
            System.out.println("Wrong choice");
        }
        if(database.hotel.getRoom(floor,room).getStatus().equals(Status.AVAILABLE)){
            System.out.println("This room is available!");
        }else if(database.hotel.getRoom(floor,room).getStatus().equals(Status.RESERVED)){
            System.out.println("This room is booked from "+ database.hotel.getRoom(floor,room).getFrom()+" to "+ database.hotel.getRoom(floor,room).getTo());
        }
    }

    public void reserveRoom() {
        int floor = getInt("Enter floor");
        if(floor < 0 || floor > 10){
            System.out.println("Wrong choice");
        }
        int room = getInt("Enter room");
        if(database.hotel.getRoomsInFloor(floor) < room || room < 0) {
            System.out.println("Wrong choice");
        }

        System.out.println("Please choose date: ");
        String fromStr = getString("Enter from date (yyyy-MM-dd): ");
        String toStr= getString("Enter to date (yyyy-MM-dd): ");


        if(database.hotel.getRoom(floor,room).getStatus().equals(Status.RESERVED)){
            System.out.println("This room is not availabe from "+ database.hotel.getRoom(floor,room).getFrom()+" to "+ database.hotel.getRoom(floor, room).getTo());

        }else{
            LocalDate from = LocalDate.parse(fromStr);
            LocalDate to = LocalDate.parse(toStr);


            database.hotel.getRoom(floor,room).setStatus(Status.RESERVED);
            database.hotel.getRoom(floor,room).setFrom(from);
            database.hotel.getRoom(floor,room).setTo(to);
        }

    }

    public void showActiveBooking() {
        User user = new User();
        CurrentUser currentUser=new CurrentUser();
        List<String> activeBookings;


    }

    public void showHistory() {
        System.out.println("Which of User's history do you want to show ?");
        //code..
        for (String s : getUser().getHistory()) {
            System.out.println(s);
        }



    }

    public void cancelReserve() {


    }
}