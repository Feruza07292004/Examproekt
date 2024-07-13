package entity;

import Enum.RoomType;
import Enum.Status;

import java.time.LocalDate;
import java.util.UUID;

public class Rooms {
    private final String id = UUID.randomUUID().toString();
    private int floor;
    private int room;
    private Status status;
    private RoomType type;
    private double price;
    private LocalDate from ;
    private LocalDate to ;


    public Rooms(int floor, int room, double price, RoomType type) {
        this.floor = floor;
        this.room = room;
        this.price = price;
        this.type = type;
        status = Status.AVAILABLE;
    }

    public int getFloor() {
        return floor;
    }

    public int getRoom() {
        return room;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public LocalDate getFrom() {
        return from;
    }

    public void setFrom(LocalDate from) {
        this.from = from;
    }

    public LocalDate getTo() {
        return to;
    }

    public void setTo(LocalDate to) {
        this.to = to;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public  String getId() {
        return id;
    }


    @Override
    public String toString() {
        return " Rooms{" +
                "floor=" + floor +
                ", room=" + room +
                ", status=" + status +
                ", type=" + type+
                ", price=" + price +
                ", from=" + from +
                ", to=" + to +
                "} | ";
    }
}
