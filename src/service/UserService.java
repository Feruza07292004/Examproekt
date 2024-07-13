package service;

import db.Database;
import static util.CurrentUser.*;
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
                }
            }
        }
    }

    public void checkRoom() {
    }

    public void bookRoom() {
    }

    public void cancelBooking() {
    }

    public void showActiveBooking() {
    }

    public void showHistory() {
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
                    getUser().setBalance(enterAmount);
                }
            }

        }
    }

}