package util;

import db.Database;
import entity.Check;
import enums.CheckStatus;

import java.time.LocalDate;

public class RoomChecker implements Runnable {
    private final Database database = Database.getInstance();

    @Override
    public void run() {
        while (true) {
            checkBookings();
            try {
                Thread.sleep(60 * 60 * 1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private void checkBookings() {
        LocalDate today = LocalDate.now();
        for (Check check : database.checks) {
            if (check.getCheckStatus() == CheckStatus.ACTIVE && check.getTo().isBefore(today)) {
                check.setCheckStatus(CheckStatus.INACTIVE);
                System.out.println("Booking expired: " + check);
            }
        }
    }
}