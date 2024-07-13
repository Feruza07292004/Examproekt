package entity;

import enums.RoomType;

import java.util.UUID;

public class Rooms {
    private final String id = UUID.randomUUID().toString();
    private int floor;
    private int room;
    private RoomType type;
    private double price;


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


    @Override
    public String toString() {
        return " Rooms{" +
                "floor=" + floor +
                ", room=" + room +
                ", type=" + type+
                ", price=" + price +
                "} | ";
    }
}
