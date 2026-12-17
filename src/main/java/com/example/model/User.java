package com.example.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class User {

    private int id;
    private String username;
    private String email;
    private String password;
    private String role;

    public User() {
        super();
    }

    public User(int id, String username, String email, String password, String role) {
        super();
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
        this.role = role;
    }
}