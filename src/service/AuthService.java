package service;

import db.Database;
import entity.User;
import util.RoomChecker;

import java.util.Optional;
import java.util.regex.Pattern;
import static util.CurrentUser.*;
import static util.Utils.*;

public class AuthService {
    UserService userService = UserService.getInstance();
    AdminService adminService = AdminService.getInstance();
    Database database = Database.getInstance();

    public void service() {
        Thread bookingCheckerThread = new Thread(new RoomChecker());
        bookingCheckerThread.setDaemon(true);
        bookingCheckerThread.start();
        while (true) {
            switch (getInt("""
                    0 exit
                    1 Sign in
                    2 Sign up
                    """)) {
                case 0 -> {
                    System.out.println("bye bye");
                    return;
                }
                case 1 -> {
                    signIn();
                }
                case 2 -> {
                    signUp();
                }
            }
        }
    }

    public void signIn() {
        boolean signIn = false;
        String email = getString("enter email");
        String password = getString("enter password");
        for (User user : Database.getInstance().users) {
            if (user.getEmail().equals(email) && user.getPassword().equals(password)) {
                System.out.println("sign in successfully!");
                setUser(user);
                signIn = true;
                break;
            }
        }
        if (!signIn) {
            System.out.println("No user found!");
            return;
        }
        if (getUser().getEmail().equals(database.users.get(0).getEmail())) {
            adminService.servise();
        } else {
            userService.service();
        }

    }

    public void signUp() {
        String email;
        while (true) {
            email = getString("enter email");
            if (checkEmail(email)) {
                System.out.println("Valid email format!");
                break;
            } else {
                System.out.println("Invalid email format!");
            }
        }

        String password;
        while (true) {
            password = getString("enter password");
            if (checkPassword(password)) {
                System.out.println("Valid Password format!");
                break;
            } else {
                System.out.println("Invalid Password format!");
            }
        }

        String name = getString("enter name");

        if (getUserByEmail(email).isPresent()) {
            System.out.println("this email already registered, please sign in!");
            return;
        }

        User user = new User(email, name, password);

        Database.getInstance().users.add(user);

        System.out.println("user created successfully!");
    }

    public static Optional<User> getUserByEmail(String email) {
        for (User user : Database.getInstance().users) {
            if (user.getEmail().equals(email)) {
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }

    public boolean checkEmail(String email) {
        return Pattern.matches("([^\\d])(\\w{1,})(@)(\\p{Lower}{1,})(\\.)(\\p{Lower}{2,6})", email);
    }

    public boolean checkPassword(String password) {
        return password.length() > 3;
    }
}