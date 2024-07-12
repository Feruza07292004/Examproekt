package Entity;

public class Hotel {
    private Rooms[][] rooms;

    public Hotel() {
        int[][] roomsFloor = {
                {10},
                {12},
                {8},
                {7},
                {10},
                {9},
                {8},
                {15},
                {10},
                {9}
        };

        rooms = new Rooms[roomsFloor.length][];
        for (int i = 0; i < roomsFloor.length; i++) {
            rooms[i] = new Rooms[roomsFloor[i].length];
            for (int j = 0; j < roomsFloor[i].length; j++) {
                rooms[i][j] = new Rooms(i + 1, j + 1);
            }
        }
    }

    public Rooms getRoom(int floor, int room) {
        if (floor < 1 || floor > 10 || room < 1 || room > 15) {
            System.out.println("Wrong information");
        }
        return rooms[floor][room];
    }
}
