import Entity.User;
import Service.AdminService;
import Service.UserEnum;
import Service.UserService;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<User> Users = new ArrayList<>();
    static int[][] rooms = new int[5][30];

    static Scanner scanner = new Scanner(System.in);
    static Scanner intScanner = new Scanner(System.in);

    static User user = null;
    static String userType = null;

    public static void main(String[] args) {

        Users.add(new User("admin", "admin", UserEnum.ADMIN));

        while (true) {

            System.out.println("""
                    1.Sign in
                    2.Sign Up
                    """);

            switch (intScanner.nextInt()) {
                case 1 -> signIn();
                case 2 -> signUp();
                default -> System.out.println("Invalid choice, please try again");
            }
        }
    }

    private static void signUp() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();

        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();

        System.out.println("User signed up successfully!");

        Users.add(new User(username, password));
    }

    private static void signIn() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();

        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();

        boolean userFound = false;
        for (User u : Users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                System.out.println("User signed in successfully!");
                user = u;
                userType = user.getUserType().name();
                userFound = true;
                break;
            }
        }

        if (!userFound) {
            System.out.println("Invalid username or password, please try again.");
            return;
        }

        if (userType.equals(UserEnum.ADMIN.name())) {
            adminPanel(scanner);
        } else {
            userPanel(scanner);
        }
    }

    public static void userPanel(Scanner scanner) {
        while (true) {
            System.out.println("1) Check room");
            System.out.println("2) Book room");
            System.out.println("3) Cancel booking");
            System.out.println("4) Show active booking");
            System.out.println("5) History");
            System.out.println("6) Balance");
            System.out.println("0) Exit");

            System.out.print("Choose an action: ");
            int choice = intScanner.nextInt();

            switch (choice) {
                case 1 -> UserService.checkRoom();
                case 2 -> UserService.bookRoom();
                case 3 -> UserService.cancelBooking();
                case 4 -> UserService.showActiveBooking();
                case 5 -> UserService.showHistory();
                case 6 -> UserService.showBalance();
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid choice, please try again.");
            }
        }
    }

    public static void adminPanel(Scanner scanner) {
        while (true) {
            System.out.println("1) Check rooms");
            System.out.println("2) Reserve room");
            System.out.println("3) Show active booking");
            System.out.println("4) History (all - by user - between dates)");
            System.out.println("5) Cancel reserve");
            System.out.println("0) Exit");

            System.out.print("Choose an action: ");
            int choice = intScanner.nextInt();

            switch (choice) {
                case 1 -> AdminService.checkRooms();
                case 2 -> AdminService.reserveRoom();
                case 3 -> AdminService.showActiveBooking();
                case 4 -> AdminService.showHistory();
                case 5 -> AdminService.cancelReserve();
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid choice, please try again.");
            }
        }
    }
}