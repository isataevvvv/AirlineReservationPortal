public class Passenger {
    private String name;
    private String passportNumber;
    private String phone;
    private int flightsCount;

    public Passenger() {
        this("Unknown", "", "");
    }

    public Passenger(String name, String passportNumber, String phone) {
        this.name = name;
        this.passportNumber = passportNumber;
        this.phone = phone;
        this.flightsCount = 0;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPassportNumber() { return passportNumber; }
    public void setPassportNumber(String passportNumber) { this.passportNumber = passportNumber; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public int getFlightsCount() { return flightsCount; }
    public void setFlightsCount(int flightsCount) { this.flightsCount = flightsCount; }

    public void addFlight() { flightsCount++; }

    public boolean isFrequentFlyer() { return flightsCount >= 3; }

    public boolean hasMoreFlightsThan(Passenger other) {
        return this.flightsCount > other.flightsCount;
    }

    @Override
    public String toString() {
        return String.format("Passenger{name='%s', passport='%s', phone='%s', flights=%d}",
                name, passportNumber, phone, flightsCount);
    }
}