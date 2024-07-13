package entity;

import java.time.LocalDate;
import java.util.UUID;

import Enum.RoomType;

public class Rooms {
    private final String id = UUID.randomUUID().toString();
    private int floor;
    private int room;
    private RoomType type;
    private double price;
    private LocalDate from;
    private LocalDate to;

    public Rooms(int floor, int room, double price, RoomType type) {
        this.floor = floor;
        this.room = room;
        this.price = price;
        this.type = type;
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

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return " Rooms{" +
                "floor=" + floor +
                ", room=" + room +
                ", type=" + type +
                ", price=" + price +
                ", from=" + from +
                ", to=" + to +
                "} | ";
    }
}
