// src/main/java/admin/AdminPanel.java
package com.example;



import java.util.List;

public class AdminPanel {
    public void listCustomers() {
        CustomerService service = new CustomerService();
        List<Customer> customers = service.getAllCustomers();
        System.out.println("\nTüm Müşteri Listesi:");
        for (Customer c : customers) {
            System.out.println(c);
        }
    }
}