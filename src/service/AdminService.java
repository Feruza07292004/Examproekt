package service;

import db.Database;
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

    }

    public void reserveRoom() {

    }

    public void showActiveBooking() {

    }

    public void showHistory() {

        }


    public void cancelReserve() {}


    }

