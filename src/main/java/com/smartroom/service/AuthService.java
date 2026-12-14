package com.smartroom.service;

import com.password4j.Password;

public class AuthService {

    public String hash(String password) {
        return Password.hash(password)
                .addRandomSalt()
                .withArgon2()
                .getResult();
    }

    public boolean verify(String password, String hash) {
        return false;
    }
}
