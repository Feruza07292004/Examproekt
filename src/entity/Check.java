package entity;

import java.time.LocalDate;
import java.util.UUID;
import enums.CheckStatus;

public class Check {
    private String id = UUID.randomUUID().toString();
    private User user;
    private int floor;
    private int room;
    private CheckStatus checkStatus;
    private LocalDate from;
    private LocalDate to;

    public String getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public int getFloor() {
        return floor;
    }

    public int getRoom() {
        return room;
    }

    public CheckStatus getCheckStatus() {
        return checkStatus;
    }

    public LocalDate getFrom() {
        return from;
    }

    public LocalDate getTo() {
        return to;
    }

    public void setCheckStatus(CheckStatus checkStatus) {
        this.checkStatus = checkStatus;
    }

    public Check(User user, int floor, int room, LocalDate from, LocalDate to) {
        this.user = user;
        this.floor = floor;
        this.room = room;
        this.checkStatus = CheckStatus.ACTIVE;
        this.from = from;
        this.to = to;
    }

    @Override
    public String toString() {
        return "Check{" +
                "id='" + id + '\'' +
                ", user=" + user.getEmail() +
                ", floor=" + floor +
                ", room=" + room +
                ", checkStatus=" + checkStatus +
                ", from=" + from +
                ", to=" + to +
                '}';
    }
}
