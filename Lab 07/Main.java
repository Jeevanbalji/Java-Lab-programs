 
 class BusReservation {
    int seat = 0;

    void bookWithoutSync(String name) {
        if (seat == 0) {
            try {
                Thread.sleep(100);
            } catch (Exception e) {
            }

            seat = 1;
            System.out.println(name + " booked the seat");
        } else {
            System.out.println(name + " could not book");
        }
    }

    synchronized void bookWithSync(String name) {
        if (seat == 0) {
            seat = 1;
            System.out.println(name + " booked the seat");
        } else {
            System.out.println(name + " could not book");
        }
    }
}

public class Main {
 public static void main(String[] args) throws Exception {

    BusReservation b = new BusReservation();

    System.out.println("Without Synchronization:");

    Thread t1 = new Thread(new Runnable() {
        public void run() {
            b.bookWithoutSync("Customer 1");
        }
    });

    t1.start();
    t1.join();

    b.seat = 0;

    System.out.println("\nWith Synchronization:");

    Thread t2 = new Thread(new Runnable() {
        public void run() {
            b.bookWithSync("Customer 2");
        }
    });

    t2.start();
    t2.join();
}
}