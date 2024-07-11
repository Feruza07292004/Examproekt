package Entity;

import java.time.LocalDate;

public class Rooms {
    private int floor;
    private int room;
    private Status status;
    private double price = 10;
    private LocalDate from ;
    private LocalDate to ;


    public Rooms(int floor, int room) {
        this.floor = floor;
        this.room = room;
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

    @Override
    public String toString() {
        return "Rooms{" +
                "floor=" + floor +
                ", room=" + room +
                ", status=" + status +
                ", price=" + price +
                ", from=" + from +
                ", to=" + to +
                '}';
    }
}
