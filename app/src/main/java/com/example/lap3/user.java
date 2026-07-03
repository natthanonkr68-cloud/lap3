package com.example.lap3;

public class user {
    //Attribute
    String id;
    String username;
    String email;
    String password;

    public void login() {
        System.out.println(id + ":" + username + "(" + email + password + ")");
    }
}
