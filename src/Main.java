import Entity.Hotel;
import Entity.Rooms;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static Scanner strScanner = new Scanner(System.in);
    public static void main(String[] args) {

<<<<<<< HEAD
=======
    }
    public static void check(String msg){
        try {
            System.out.println(msg);
            scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.nextLine();
            check(msg);
        }
    }
    public static void check(){
        try {
            scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.nextLine();
            check();
        }
>>>>>>> new-branch-name
    }
}