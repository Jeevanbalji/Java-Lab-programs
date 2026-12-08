
import java.util.*;

class SeatAlreadyBookedException extends Exception {
}

class Reservation {
    int seat[] = new int[5];

    void book(int n) throws SeatAlreadyBookedException {

        if (n < 1 || n > 5) {
            throw new IllegalArgumentException();
        }

        if (seat[n - 1] == 1) {
            throw new SeatAlreadyBookedException();
        }

        seat[n - 1] = 1;
        System.out.println("Seat booked!");
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        for (int i = 1; i <= 3; i++) {

            try {
                System.out.print("Enter seat number: ");
                int n = sc.nextInt();

                r.book(n);
            }

            catch (InputMismatchException e) {
                System.out.println("Enter numbers only!");
                sc.next();
            }

            catch (IllegalArgumentException e) {
                System.out.println("Invalid seat number!");
            }

            catch (SeatAlreadyBookedException e) {
                System.out.println("Seat already booked!");
            }

            finally {
                System.out.println("Transaction completed.\n");
            }
        }

        sc.close();
    }
}
