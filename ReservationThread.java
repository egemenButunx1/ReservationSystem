package com.example;


public class ReservationThread extends Thread {
    private Reservation reservation;

    public ReservationThread(Reservation reservation) {
        this.reservation = reservation;
    }

    @Override
    public void run() {
        ReservationService service = new ReservationService();
        service.addReservation(reservation);
        System.out.println("Rezervasyon eklendi: Oda No " + reservation.getRoomNumber());
    }
}