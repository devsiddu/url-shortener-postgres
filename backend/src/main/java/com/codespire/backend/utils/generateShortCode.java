package com.codespire.backend.utils;

import java.util.Random;

import org.springframework.stereotype.Component;

@Component
public class generateShortCode {

    private String CHAR_SET = "1234567890ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private int SIZE = 6;
    private Random RANDOM = new Random();

    public String generate() {
        StringBuilder builder = new StringBuilder(SIZE);

        for (int i = 0; i < SIZE; i++) {
            builder.append(CHAR_SET.charAt(RANDOM.nextInt(CHAR_SET.length())));
        }

        return builder.toString();
    }
}
