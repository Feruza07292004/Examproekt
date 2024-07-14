package service;

import static util.CurrentUser.getUser;
import static util.Utils.getInt;

import db.Database;
import entity.Check;

import enums.CheckStatus;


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
}





