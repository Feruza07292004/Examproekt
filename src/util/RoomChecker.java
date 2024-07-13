package src.util;

import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;

import db.Database;
import entity.RoomStatus;
import entity.Rooms;

public class RoomChecker {
    public void start() {
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                checkRooms();
            }
        }, 0, 60000); // Проверка каждые 60 секунд
    }

    private void checkRooms() {
        Date now = new Date();
        for (Rooms room : Database.getRooms()) {
            if (room.getStatus() == RoomStatus.OCCUPIED && room.getEndDate().before(now)) {
                room.setStatus(RoomStatus.AVAILABLE);
                Database.getHistory().add(room);
                System.out.println("Комната " + room.getId() + " теперь доступна и перенесена в историю.");
            }
        }
    }
}