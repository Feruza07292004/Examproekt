import Entity.User;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static Scanner strScanner = new Scanner(System.in);
    static ArrayList<User> users = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            switch (check(
                    """
                                                        
                            0. Exit
                            1. Sing in
                            2. Sing up"""
            )) {
                case 0 -> {
                    return;
                }
                case 1 -> {
                    System.out.println("Enter username");
                    signIn(strScanner.nextLine());
                }
                case 2 -> {
                    System.out.println("Enter username");
                    String username = strScanner.nextLine();
                    signUp(username);
                }
            }
        }
    }
    public static void signUp(String username) {
        if (!isExistUser(username)) {
            System.out.println("Enter password");
            String password = strScanner.nextLine();
            User newUser = new User(username, password);
            users.add(newUser);
            System.out.println("Succesfully signed Up");
        } else {
            System.out.println("User Name already exist. Please try again!");
        }
    }
    public static void signIn(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                int count = 3;
                System.out.println("Enter password");
                String password = strScanner.nextLine();
                while (count > 0) {
                    if (user.getPassword().equals(password)) {
                        System.out.println("Welcome " + username + " ! ");
                        break;
                    } else {
                        System.out.println("Password is wrong please try again! You have  " + count + " chances!");
                        count--;
                    }
                }
            } else {
                System.out.println("This username does not exist!");
            }
        }

    }
    private static boolean isExistUser(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username))
                return true;
        }
        return false;
    }
    public static int check(String msg) {
        try {
            System.out.println(msg);
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.nextLine();
             return check(msg);
        }
    }

    public static int check() {
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.nextLine();
            return check();
        }
    }
}