package railwayreservation;

import java.util.*;

public class booking {

    static int ua = 1;
    static int ma = 1;
    static int la = 1;
    static int ra = 1;
    static int wa = 1;

    static Queue<Integer> wait = new LinkedList<>();
    static Queue<Integer> r = new LinkedList<>();
    static List<Integer> booked = new ArrayList<>();

    static List<Integer> up = new ArrayList<>(Arrays.asList(1));
    static List<Integer> mp = new ArrayList<>(Arrays.asList(1));
    static List<Integer> lp = new ArrayList<>(Arrays.asList(1));
    static List<Integer> rp = new ArrayList<>(Arrays.asList(1));
    static List<Integer> wp = new ArrayList<>(Arrays.asList(1));
    static Map<Integer, Passenger> map = new HashMap<>();

    // Book confirmed ticket
    public static void bookticket(Passenger p, Integer num, String alloted) {
        p.num = num;
        p.allocated = alloted;
        map.put(p.pid, p);
        booked.add(p.pid);

        System.out.println("Your ticket is: " + num + " " + alloted);
        System.out.println("_____________Booked Successfully_________________");
    }

    // Book RAC ticket
    public static void rbook(Passenger p, Integer num, String allocate) {
        p.num = num;
        p.allocated = allocate;
        map.put(p.pid, p);
        r.add(p.pid);
    }

    // Book Waiting list ticket
    public static void wbook(Passenger p, Integer num, String allocate) {
        p.num = num;
        p.allocated = allocate;
        map.put(p.pid, p);
        wait.add(p.pid);
    }

    // Cancel ticket
    public static void canceltic(int cid) {
        Passenger person = map.get(cid);
        if (person == null) {
            System.out.println("Invalid passenger ID");
            return;
        }

        // Remove passenger from booked list
        int personnum = person.num;
        map.remove(cid);
        booked.remove((Integer) cid);

        // If RAC available, promote RAC to confirmed
        if (!r.isEmpty()) {
            int racId = r.poll();
            Passenger racPassenger = map.get(racId);
            if (racPassenger != null && !rp.isEmpty()) {
                racPassenger.num = rp.get(0);
                racPassenger.allocated = "rac";
                rp.remove(0);
                ra++;
                // Now promote from waiting list to RAC if available
                if (!wait.isEmpty() && !wp.isEmpty()) {
                    int waitId = wait.poll();
                    Passenger waitPassenger = map.get(waitId);
                    waitPassenger.num = rp.get(0);
                    waitPassenger.allocated = "rac";
                    rp.remove(0);
                    r.add(waitId);
                    wa++;
                    ra--;
                }
                // Confirm ticket for person who canceled
                Main.bookticket(person);
            }
        } else {
            System.out.println("Ticket canceled for passenger ID: " + cid);
        }
    }

    // Display passengers list
    public static void passengerList() {
        if (map.size() == 0) {
            System.out.println("No passengers available");
        } else {
            for (Passenger p : map.values()) {
                System.out.println("Passenger ID: " + p.pid);
                System.out.println("Passenger Name: " + p.name);
                System.out.println("Passenger Age: " + p.age);
                System.out.println("Passenger Seat: " + p.num + " " + p.allocated);
                System.out.println("--------------------------------");
            }
        }
    }
}
