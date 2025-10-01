package com.ecommers.demo.ecommers.dto;
public class IdGenerator {
    private static long idCounter = 0;

    public static synchronized long generateId() {
        return idCounter++;
    }
}