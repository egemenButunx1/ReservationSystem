package com.example;

import java.time.LocalDate;

public class Reservation {
    private int id;
    private int customerId;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private int roomNumber;

    public Reservation(int id, int customerId, LocalDate checkIn, LocalDate checkOut, int roomNumber) {
        this.id = id;
        this.customerId = customerId;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.roomNumber = roomNumber;
    }

    public Reservation(int customerId, LocalDate checkIn, LocalDate checkOut, int roomNumber) {
        this.customerId = customerId;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.roomNumber = roomNumber;
    }

    public int getId() {
        return id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public int getRoomNumber() {
        return roomNumber;
    }
}
