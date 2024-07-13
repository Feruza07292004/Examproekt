// package util;

// import java.time.chrono.ChronoLocalDate;
// import java.util.Date;
// import java.util.Timer;
// import java.util.TimerTask;

// import db.Database;
// import entity.Rooms;

// import static Enum.Status.*;
// import static util.CurrentUser.*;

// public class RoomChecker {
// public void start() {
// Timer timer = new Timer();
// timer.schedule(new TimerTask() {
// @Override
// public void run() {
// // checkRooms();
// }
// }, 0, 60000); // Проверка каждые 60 секунд
// }

// // private void checkRooms() {
// // ChronoLocalDate now = new ChronoLocalDate
// // if (room.getStatus() == RESERVED && room.getFrom().isBefore(now) &&
// room.getTo().isAfter(now)) {
// // room.setStatus(AVAILABLE);
// // getUser().getHistory().add(room);
// // System.out.println("Комната теперь доступна и перенесена в историю.");
// // }
// // }
// }