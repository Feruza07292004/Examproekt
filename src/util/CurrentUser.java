package util;

import entity.User;

public class CurrentUser {
    public static User user;

    public static User getUser() {
        return user;
    }

    public static void setUser(User currentUser) {
        user = currentUser;
    }
}
