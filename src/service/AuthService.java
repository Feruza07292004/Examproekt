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
        String emailUsername = getString("Enter email/username");
        String password = getString("Enter password");
        int index = emailUsername.indexOf('@');
        if(index >-1){
            for (User user : Database.getInstance().users) {
                if (user.getEmail().equals(emailUsername) && user.getPassword().equals(password)) {
                    System.out.println("Sign in successfully!");
                    setUser(user);
                    signIn = true;
                    break;
                }
            }
            if (!signIn) {
                System.out.println("No user found!");
                return;
            }
        } else {
            for (User user : Database.getInstance().users) {
                if (user.getUsername().equals(emailUsername) && user.getPassword().equals(password)) {
                    System.out.println("Sign in successfully!");
                    setUser(user);
                    signIn = true;
                    break;
                }
            }
            if (!signIn) {
                System.out.println("No user found!");
                return;
            }
        }



        if (getUser().getEmail().equals(database.users.get(0).getEmail())) {
            adminService.service();
        } else {
            userService.service();
        }
    }

    public void signUp() {
        String email;
        while (true) {
            email = getString("Enter email");
            if (checkEmail(email)) {
                System.out.println("Valid email format!");
                break;
            } else {
                System.out.println("Invalid email format!");
            }
        }

        String username;
        while (true){
            username = getString("Enter username");
            if (checkUserName(username))
                break;
        }


        String password;
        while (true) {
            password = getString("Enter password");
            if (checkPassword(password)) {
                System.out.println("Valid Password format!");
                break;
            } else {
                System.out.println("Invalid Password format!");
            }
        }


        if (getUserByEmail(email).isPresent()) {
            System.out.println("This email already registered, please sign in!");
            return;
        }

        User user = new User(email, username, password);

        Database.getInstance().users.add(user);

        System.out.println("User created successfully!");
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

    public boolean checkUserName(String username){
        for (User user1 : database.users) {
            if(user1.getUsername().equals(username)){
                System.out.println("This username already exists");
                return false;
            }
        }
        return true;
    }
}