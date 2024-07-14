package service;

import static util.CurrentUser.getUser;
import static util.Utils.getInt;

public class AdminService {
    public void service() {
        while (true) {
            switch (getInt("""
                                        
                    0. Exit
                    1 .Check rooms
                    2. Reserve room
                    3. Show active booking
                    4. Show history
                    5. Cancale reserve
                    6. Show balance""")) {
                case 0 -> {
                    return;
                }
                case 1 -> {
                }
                case 2 -> {
                }
                case 3 -> {
                }
                case 4 -> {
                }
                case 5 -> {
                }
                case 6 -> {
                    showBalance();
                }
            }
        }
    }

    public void checkRooms() {
    }

    public void reserveRoom() {
    }

    public void showActiveBooking() {
    }

    public void showHistory() {
    }

    public void cancelReserve() {
    }

    public void showBalance() {
        System.out.println("Balance: " + getUser().getBalance());
    }
    static AdminService adminService ;
    private AdminService() {}

    public static AdminService getInstance() {
        if(adminService == null){
            adminService = new AdminService();
        }
        return adminService;
    }

}