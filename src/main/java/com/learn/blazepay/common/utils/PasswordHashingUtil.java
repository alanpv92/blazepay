package com.learn.blazepay.common.utils;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PasswordHashingUtil {

    private final int rounds;

    public PasswordHashingUtil(@Value("${security.password.bcrypt.rounds:12}") int rounds) {
        this.rounds = rounds;
    }

    public String hashPassword(String rawPassword) {
        return BCrypt.hashpw(
                rawPassword,
                BCrypt.gensalt(rounds)
        );
    }

    public boolean verifyPassword(
            String rawPassword,
            String hashedPassword) {

        return BCrypt.checkpw(rawPassword, hashedPassword);
    }
}
