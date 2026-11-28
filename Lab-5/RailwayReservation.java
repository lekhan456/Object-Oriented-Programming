import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    boolean[] seats = new boolean[10];

       void reserveSeat(int seatNumber)
            throws SeatAlreadyBookedException {

        if (seatNumber < 1 || seatNumber > 10) {
            throw new IllegalArgumentException(
                "Invalid seat number! Enter between 1 and 10."
            );
        }

        if (seats[seatNumber - 1]) {
            throw new SeatAlreadyBookedException(
                "Seat " + seatNumber + " is already booked!"
            );
        }

        seats[seatNumber - 1] = true;
        System.out.println(
            "Seat " + seatNumber + " reserved successfully!"
        );
    }
}

public class RailwayReservation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Reservation reservation = new Reservation();

        System.out.println("RAILWAY RESERVATION SYSTEM");
        System.out.println("Available seats: 1 to 10");

        try {
            System.out.print("Enter seat number to reserve: ");
            int seat1 = sc.nextInt();
            reservation.reserveSeat(seat1);
            
            System.out.print("Enter seat number again: ");
            int seat2 = sc.nextInt();
            reservation.reserveSeat(seat2);


        } catch (SeatAlreadyBookedException e) {
            System.out.println("Booking Error: " + e.getMessage());

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid Input: " + e.getMessage());

        } catch (java.util.InputMismatchException e) {
            System.out.println("Input Error: Please enter a valid integer.");

        } 

         finally {
            System.out.println("\nTransaction completed.");
            System.out.println("Lekhan K.M (1WN25CS123)\n");

                        sc.close();
        }
    }
}