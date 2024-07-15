package entity;

import enums.RoomType;

import java.util.UUID;

public class Hotel {
    private final String id = UUID.randomUUID().toString();
    private Rooms[][] rooms;

    public Hotel() {
        int[][] roomsFloor = {
                {1, 2, 3, 4, 5, 6, 7, 8, 9, 10},
                {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12},
                {1, 2, 3, 4, 5, 6, 7, 8},
                {1, 2, 3, 4, 5, 6, 7},
                {1, 2, 3, 4, 5, 6, 7, 8, 9, 10},
                {1, 2, 3, 4, 5, 6, 7, 8, 9},
                {1, 2, 3, 4, 5, 6, 7, 8},
                {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15},
                {1, 2, 3, 4, 5, 6, 7, 8, 9, 10},
                {1, 2, 3, 4, 5, 6, 7, 8, 9}
        };

        rooms = new Rooms[10][];
        for (int i = 0; i < 10; i++) {
            rooms[i] = new Rooms[roomsFloor[i].length];
            for (int j = 0; j < roomsFloor[i].length; j++) {
                if ((i == 2 && j == 5) || (i == 4 && j == 5) || (i == 4 && j == 6)
                        || (i == 8 && j == 2) || (i == 6 && j == 8) || (i == 9 && j == 8)) {
                    rooms[i][j] = new Rooms(i + 1, j + 1, 50, RoomType.LUXE);
                } else if ((i == 0 && j == 3) || (i == 0 && j == 5) || (i == 3 && j == 6)
                        || (i == 2 && j == 0) || (i == 6 && j == 7) || (i == 5 && j == 4)
                        || (i == 9 && j == 4) || (i == 8 && j == 4)) {
                    rooms[i][j] = new Rooms(i + 1, j + 1, 30, RoomType.DELUXE);
                } else {
                    rooms[i][j] = new Rooms(i + 1, j + 1, 10, RoomType.STANDARD);
                }
            }
        }
    }
    public int getRoomsInFloor(int floor){
        return rooms[--floor].length;
    }

    public void showRooms() {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < rooms[i].length; j++) {
                System.out.print(rooms[i][j]);
            }
            System.out.println();
        }
    }

    public Rooms getRoom(int floor, int room) {
        if (floor < 1 || floor > rooms.length || room < 1 || room > rooms[floor - 1].length) {
            System.out.println("Wrong information");
            return null;
        }
        return rooms[floor - 1][room - 1];
    }
}
