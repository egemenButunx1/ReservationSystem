package com.example;


import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        CustomerService customerService = new CustomerService();
        AdminPanel panel = new AdminPanel();

        Customer customer1 = new Customer("Ahmet", "Yılmaz", "ahmet@mail.com");
        customerService.addCustomer(customer1);

        Reservation reservation1 = new Reservation(1, LocalDate.of(2025, 8, 10), LocalDate.of(2025, 8, 15), 101);
        Reservation reservation2 = new Reservation(1, LocalDate.of(2025, 8, 20), LocalDate.of(2025, 8, 25), 102);

        ReservationThread thread1 = new ReservationThread(reservation1);
        ReservationThread thread2 = new ReservationThread(reservation2);

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        panel.listCustomers();
    }
}