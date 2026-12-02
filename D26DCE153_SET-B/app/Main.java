package com.company.kitchen.app;

import kitchen.model.Counter;
import kitchen.model.DaySales;
import kitchen.model.DineInCounter;
import kitchen.model.OnlineCounter;

public class Main {
    public static void main(String[] args) {
        //Create one shared DaySales object
        DaySales sales = new DaySales();

        // Create the two counters and keep them in an array of type Counter
        String[] dineInItems = {"Pizza", "Soup", "Sushi", "Pasta"};
        String[] onlineItems = {"Soup", "Pasta", "Burger", "Pizza"};

        Counter[] counters = {
            new DineInCounter(dineInItems, sales),
            new OnlineCounter(onlineItems, sales)
        };

        // Create a Thread for each counter (with counter's name) and start it
        Thread[] threads = new Thread[counters.length];
        for (int i = 0; i < counters.length; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }

        //wait until both threads finish
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        //print summary
        System.out.println("---- Day summary ----");
        int totalRejected = 0;
        for (Counter c : counters) {
            System.out.println(c.getName() + ": " + c.getBills() + " bill(s), "
                    + c.getRejected() + " rejected, Rs. " + c.getAmount());
            totalRejected += c.getRejected();
        }
        System.out.println("total bills: " + sales.getBillCount());
        System.out.println("rejected: " + totalRejected);
        System.out.println("day total: Rs. " + sales.getTotal());
    }
}
