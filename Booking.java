public class Booking {
    private String bookingId;
    private Passenger passenger;
    private Flight flight;
    private double finalPrice;
    private boolean confirmed;

    public Booking() {
        this("N/A", null, null);
    }

    public Booking(String bookingId, Passenger passenger, Flight flight) {
        this.bookingId = bookingId;
        this.passenger = passenger;
        this.flight = flight;
        this.finalPrice = 0;
        this.confirmed = false;
    }

    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }

    public Passenger getPassenger() { return passenger; }
    public void setPassenger(Passenger passenger) { this.passenger = passenger; }

    public Flight getFlight() { return flight; }
    public void setFlight(Flight flight) { this.flight = flight; }

    public double getFinalPrice() { return finalPrice; }
    public void setFinalPrice(double finalPrice) { this.finalPrice = finalPrice; }

    public boolean isConfirmed() { return confirmed; }
    public void setConfirmed(boolean confirmed) { this.confirmed = confirmed; }

    // Confirms the booking if a seat is available; frequent flyers get 10% off
    public boolean confirm() {
        if (confirmed) {
            return true;
        }
        if (!flight.bookSeat()) {
            System.out.println(bookingId + ": no seats on " + flight.getFlightNumber()
                    + " for " + passenger.getName());
            return false;
        }
        double price = flight.getPrice();
        if (passenger.isFrequentFlyer()) {
            price = price * 0.9;
        }
        finalPrice = price;
        confirmed = true;
        passenger.addFlight();
        System.out.printf("%s: %s booked %s, paid %.2f%n",
                bookingId, passenger.getName(), flight.getFlightNumber(), finalPrice);
        return true;
    }

    public boolean hasHigherPriceThan(Booking other) {
        return this.finalPrice > other.finalPrice;
    }

    @Override
    public String toString() {
        String who = (passenger == null) ? "none" : passenger.getName();
        String fl = (flight == null) ? "none" : flight.getFlightNumber();
        return String.format("Booking{id='%s', passenger='%s', flight='%s', price=%.2f, confirmed=%b}",
                bookingId, who, fl, finalPrice, confirmed);
    }
}