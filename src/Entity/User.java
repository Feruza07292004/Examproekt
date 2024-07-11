package Entity;

import Service.UserEnum;

public class User {

    private String username;
    private String password;
    private UserEnum userEnum;

    public User(String string, String string2, UserEnum role) {
        this.username = string;
        this.password = string2;
        this.userEnum = role;
    }

    public User(String string, String string2) {
        this.username = string;
        this.password = string2;
        this.userEnum = UserEnum.USER;
    }

    public User() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public UserEnum getUserEnum() {
        return userEnum;
    }

    public void setUserEnum(UserEnum userEnum) {
        this.userEnum = userEnum;
    }

    public UserEnum getUserType() {
        return userEnum;
    }

}