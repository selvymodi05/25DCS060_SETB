package kitchen.app;

import kitchen.model.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        DaySales sales = new DaySales();

        Counter[] counters = {
            new DineInCounter(
                new String[]{"Pizza", "Soup", "Sushi", "Pasta"}, sales),
            new OnlineCounter(
                new String[]{"Soup", "Pasta", "Burger", "Pizza"}, sales)
        };

        Thread[] threads = new Thread[2];

        for (int i = 0; i < counters.length; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println("---- Day summary ----");
        for (Counter counter : counters) {
            System.out.println(counter.getName() + ": "
                    + counter.getBills() + " bill(s), "
                    + counter.getRejected() + " rejected, Rs. "
                    + counter.getAmount());
        }

        int totalRejected = counters[0].getRejected()
                + counters[1].getRejected();

        System.out.println("Total bills: " + sales.getBillCount());
        System.out.println("Rejected: " + totalRejected);
        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}
