package service;

import db.Database;
import Enum.*;
import entity.User;
import util.CurrentUser;

import java.util.List;


public class AdminService {
   Database database = Database.getInstance();




    public  void checkRooms(int floor, int room) {
        if(database.hotel.getRoom(floor,room).getStatus().equals(Status.AVAILABLE)){
            System.out.println("This room is available!");
        }else if(database.hotel.getRoom(floor,room).getStatus().equals(Status.RESERVED)){
            System.out.println("This room is booked from "+ database.hotel.getRoom(floor,room).getFrom()+" to "+ database.hotel.getRoom(floor,room).getTo());
        }
    }

    public void reserveRoom(int floor,int room) {
        if(database.hotel.getRoom(floor,room).getStatus().equals(Status.AVAILABLE)){
            System.out.println("This room is not availabe from "+ database.hotel.getRoom(floor,room).getFrom()+" to "+ database.hotel.getRoom(floor, room).getTo());




            System.out.println("Please choose date: ");
            database.hotel.getRoom(floor,room).setStatus(Status.RESERVED);
        }

    }

    public void showActiveBooking() {
        User user = new User();
        CurrentUser currentUser=new CurrentUser();
        List<String> activeBookings;


    }

    public void showHistory() {


    }

    public void cancelReserve() {

    }
}