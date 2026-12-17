public class Main {
    public static void main(String[] args) {
        // Flights
        Flight f1 = new Flight("KC101", "Astana", "Almaty", 25000, 90, 3);
        Flight f2 = new Flight("TK202", "Astana", "Istanbul", 150000, 300, 100);
        Flight f3 = new Flight("SU303", "Astana", "Moscow", 90000, 210, 50);

        // Passengers
        Passenger p1 = new Passenger("Aidar", "N1234567", "+7 701 111 2233");
        Passenger p2 = new Passenger("Madina", "N7654321", "+7 702 444 5566");

        System.out.println("=== Objects ===");
        System.out.println(f1);
        System.out.println(f2);
        System.out.println(f3);
        System.out.println(p1);
        System.out.println(p2);

        System.out.println("\n=== Bookings ===");
        Booking b1 = new Booking("B001", p1, f1);
        Booking b2 = new Booking("B002", p1, f2);
        Booking b3 = new Booking("B003", p1, f3);
        Booking b4 = new Booking("B004", p1, f1);   // Aidar is a frequent flyer now: -10%
        Booking b5 = new Booking("B005", p2, f1);
        Booking b6 = new Booking("B006", p2, f1);   // flight is full

        b1.confirm();
        b2.confirm();
        b3.confirm();
        b4.confirm();
        b5.confirm();
        b6.confirm();

        System.out.println("\n=== Getters and setters ===");
        System.out.println("Old price: " + f3.getPrice());
        f3.setPrice(95000);
        System.out.println("New price: " + f3.getPrice());
        p2.setPhone("+7 705 000 1122");
        System.out.println("Madina's new phone: " + p2.getPhone());

        System.out.println("\n=== Comparison ===");
        System.out.println("TK202 more expensive than KC101? " + f2.isMoreExpensiveThan(f1));
        System.out.println("KC101 shorter than SU303? " + f1.isShorterThan(f3));
        System.out.println("Aidar has more flights than Madina? " + p1.hasMoreFlightsThan(p2));
        System.out.println("B002 price higher than B004? " + b2.hasHigherPriceThan(b4));

        System.out.println("\n=== Final state ===");
        System.out.println(f1);
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(b4);
        System.out.println(b6);
    }
}