public class Flight {
    private String flightNumber;
    private String origin;
    private String destination;
    private double price;
    private int durationMinutes;
    private int availableSeats;

    public Flight() {
        this("N/A", "Unknown", "Unknown", 0.0, 0, 0);
    }

    public Flight(String flightNumber, String origin, String destination,
                  double price, int durationMinutes, int availableSeats) {
        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
        this.price = price;
        this.durationMinutes = durationMinutes;
        this.availableSeats = availableSeats;
    }

    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }

    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public double getPrice() { return price; }
    public void setPrice(double price) {
        if (price >= 0) this.price = price;
    }

    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) {
        if (durationMinutes >= 0) this.durationMinutes = durationMinutes;
    }

    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) {
        if (availableSeats >= 0) this.availableSeats = availableSeats;
    }

    // Reserves one seat; returns false if the flight is full
    public boolean bookSeat() {
        if (availableSeats > 0) {
            availableSeats--;
            return true;
        }
        return false;
    }

    public boolean isMoreExpensiveThan(Flight other) {
        return this.price > other.price;
    }

    public boolean isShorterThan(Flight other) {
        return this.durationMinutes < other.durationMinutes;
    }

    @Override
    public String toString() {
        return String.format("Flight{%s, %s -> %s, price=%.2f, duration=%d min, seats=%d}",
                flightNumber, origin, destination, price, durationMinutes, availableSeats);
    }
}