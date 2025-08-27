package railwayreservation;

public class Passenger {
    String name;
    int age;
    String preference;
    int pid;
    String allocated;
    int num;
    static int id = 1; // only counter should be static

    public Passenger(String name, int age, String preference) {
        this.name = name;
        this.age = age;
        this.preference = preference;
        this.pid = id; // assign unique ID
        id++;
        this.allocated = "";
        this.num = -1;
    }
}
