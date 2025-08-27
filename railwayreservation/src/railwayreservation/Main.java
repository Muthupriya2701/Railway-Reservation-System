package railwayreservation;

import java.util.Scanner;

public class Main {

    public static void bookticket(Passenger p) {
        // Use static methods directly, no need to create new booking object
        if (booking.wa == 0) {
            System.out.println("No seats available");
            return;
        }

        if ((p.preference.equals("l") && booking.la > 0) ||
            (p.preference.equals("m") && booking.ma > 0) ||
            (p.preference.equals("u") && booking.ua > 0)) {

            System.out.println("Ticket available");

            if (p.preference.equals("l")) {
                booking.bookticket(p, booking.lp.get(0), "l");
                booking.lp.remove(0);
                booking.la--;
            } else if (p.preference.equals("m")) {
                booking.bookticket(p, booking.mp.get(0), "m");
                booking.mp.remove(0);
                booking.ma--;
            } else if (p.preference.equals("u")) {
                booking.bookticket(p, booking.up.get(0), "u");
                booking.up.remove(0);
                booking.ua--;
            }

        } else if (booking.ua > 0) {
            System.out.println("Sorry, preferred seat not available");
            booking.bookticket(p, booking.up.get(0), "u");
            booking.up.remove(0);
            booking.ua--;
        } else if (booking.ma > 0) {
            System.out.println("Sorry, preferred seat not available");
            booking.bookticket(p, booking.mp.get(0), "m");
            booking.mp.remove(0);
            booking.ma--;
        } else if (booking.la > 0) {
            System.out.println("Sorry, preferred seat not available");
            booking.bookticket(p, booking.lp.get(0), "l");
            booking.lp.remove(0);
            booking.la--;
        } else if (booking.ra > 0) {
            System.out.println("Sorry, preferred seat not available");
            booking.rbook(p, booking.rp.get(0), "rac");
            booking.rp.remove(0);
            booking.ra--;
        } else if (booking.wa > 0) {
            System.out.println("Sorry, preferred seat not available");
            // Corrected to use waiting list seats
            booking.wbook(p, booking.wp.get(0), "waiting");
            booking.wp.remove(0);
            booking.wa--;
        }
    }

    public static void cancelticket(int cid) {
        // No need to create new booking object
        if (!booking.map.containsKey(cid)) {
            System.out.println("Invalid ID");
        } else {
            booking.canceltic(cid);
        }
    }

    public static void main(String args[]) {
        boolean loop = true;
        Scanner in = new Scanner(System.in); // Create scanner once

        while (loop) {
            System.out.println("OPTIONS \n 1.Booking \n 2.Cancel \n 3.Available seats\n 4.Passengers list \n 5.Exit");
            System.out.print("Enter your choice: ");
            int c = in.nextInt();

            switch (c) {
                case 1:
                    System.out.println("Enter your name, age, seat preference (u, m, l):");
                    String name = in.next();
                    int age = in.nextInt();
                    String preference = in.next();
                    Passenger p = new Passenger(name, age, preference);
                    bookticket(p);
                    break;

                case 2:
                    System.out.println("Enter passenger ID for cancellation:");
                    int cid = in.nextInt();
                    cancelticket(cid);
                    break;

                case 3:
                    System.out.println("Upper seats available: " + booking.ua);
                    System.out.println("Middle seats available: " + booking.ma);
                    System.out.println("Lower seats available: " + booking.la);
                    System.out.println("RAC seats available: " + booking.ra);
                    System.out.println("Waiting list seats available: " + booking.wa);
                    System.out.println("__________________________________");
                    break;

                case 4:
                    System.out.println("Passengers List:");
                    booking.passengerList(); // Call static method directly
                    break;

                case 5:
                    loop = false;
                    break;

                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }

        in.close(); // Close scanner
    }
}
