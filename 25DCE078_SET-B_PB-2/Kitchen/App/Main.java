package Kitchen.App;

import Kitchen.Model.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        Scanner sc = new Scanner(System.in);

        DaySales sales = new DaySales();

        System.out.print("Enter number of Dine-in items: ");
        int n1 = sc.nextInt();
        sc.nextLine();

        String[] dineItems = new String[n1];

        for (int i = 0; i < n1; i++) {
            System.out.print("Enter Dine-in item " + (i + 1) + ": ");
            dineItems[i] = sc.nextLine();
        }

        System.out.print("Enter number of Online items: ");
        int n2 = sc.nextInt();
        sc.nextLine();

        String[] onlineItems = new String[n2];

        for (int i = 0; i < n2; i++) {
            System.out.print("Enter Online item " + (i + 1) + ": ");
            onlineItems[i] = sc.nextLine();
        }

        Counter[] counters = {
            new DineInCounter(dineItems, sales),
            new OnlineCounter(onlineItems, sales)
        };

        Thread[] threads = new Thread[2];

        for (int i = 0; i < counters.length; i++) {

            threads[i] = new Thread(
                counters[i],
                counters[i].getName()
            );

            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }

        System.out.println("\n---- Day summary ----");

        for (Counter c : counters) {

            System.out.println(
                c.getName() + ": "
                + c.getBills() + " bill(s), "
                + c.getRejected() + " rejected, Rs. "
                + c.getAmount()
            );
        }

        int rejected = 0;

        for (Counter c : counters) {
            rejected += c.getRejected();
        }

        System.out.println("Total bills: " + sales.getBillCount());
        System.out.println("Rejected: " + rejected);
        System.out.println("Day total: Rs. " + sales.getTotal());

        sc.close();
    }
}