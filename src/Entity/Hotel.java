package Entity;

public class Hotel {
    public  Rooms[][] rooms = new Rooms[10][15];

    public Hotel() {
        for(int i = 0 ; i < 10 ; i++){
            for (int j = 0; j < 15; j++) {
                rooms[i][j] = new Rooms(i+1,j+1);
            }
        }
    }
    public Rooms getRoom(int floor, int room){
        if(floor<1 || floor > 10 || room < 1 || room > 15){
            System.out.println("Wrong information");
        }
        return rooms[floor][room];
    }
}
