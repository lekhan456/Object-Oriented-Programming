class BusReservation {
    int seats = 1;

       void bookSeatWithoutSync(String name) {
        if (seats > 0) {
            System.out.println(name + " is trying to book the seat.");

            try {
                Thread.sleep(100);
            } catch (Exception e) {
                System.out.println(e);
            }

            seats--;
            System.out.println(name + " successfully booked the seat.");
        } else {
            System.out.println(name + " failed. Seat is already booked.");
        }
    }

       synchronized void bookSeatWithSync(String name) {
        if (seats > 0) {
            System.out.println(name + " is trying to book the seat.");

            try {
                Thread.sleep(100);
            } catch (Exception e) {
                System.out.println(e);
            }

            seats--;
            System.out.println(name + " successfully booked the seat.");
        } else {
            System.out.println(name + " failed. Seat is already booked.");
        }
    }
}

public class Main12 {
    public static void main(String[] args) {

        System.out.println("Without Synchronization:");

        BusReservation bus1 = new BusReservation();

        Thread t1 = new Thread(() ->
            bus1.bookSeatWithoutSync("Customer 1"));

        Thread t2 = new Thread(() ->
            bus1.bookSeatWithoutSync("Customer 2"));

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (Exception e) {
            System.out.println(e);
        }

        // With Synchronization
        System.out.println("\nWith Synchronization:");

        BusReservation bus2 = new BusReservation();

        Thread t3 = new Thread(() ->
            bus2.bookSeatWithSync("Customer 1"));

        Thread t4 = new Thread(() ->
            bus2.bookSeatWithSync("Customer 2"));

        t3.start();
        t4.start();
    }
}
