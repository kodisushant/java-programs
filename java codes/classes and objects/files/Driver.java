public class Driver {
    private int driverId;
    private String name;
    private String mobileNumber;
    private double rating;
    private String currentLocation;
    private boolean available;

    private int ratingCount;
    private double ratingTotal;

    public Driver(int driverId, String name, String mobileNumber, double initialRating, String currentLocation) {
        this.driverId = driverId;
        this.name = name;
        this.mobileNumber = mobileNumber;
        this.rating = initialRating;
        this.currentLocation = currentLocation;
        this.available = true;
        this.ratingCount = 1;
        this.ratingTotal = initialRating;
    }

    public boolean acceptRide(Ride ride) {
        ride.setStatus(RideStatus.BOOKED);
        System.out.println("Driver " + name + " accepted ride " + ride.getRideId());
        return true;
    }

    public boolean rejectRide(Ride ride) {
        System.out.println("Driver " + name + " rejected ride " + ride.getRideId());
        return true;
    }

    public void updateLocation(String location) {
        this.currentLocation = location;
    }

    public boolean startRide(Ride ride) {
        return ride.startRide();
    }

    public boolean completeRide(Ride ride) {
        return ride.completeRide();
    }

    public void markAvailable() {
        this.available = true;
    }

    public void markUnavailable() {
        this.available = false;
    }

    // called by Customer.rateDriver()
    public boolean addRating(int newRating) {
        if (newRating < 1 || newRating > 5) {
            return false;
        }
        ratingTotal += newRating;
        ratingCount++;
        rating = ratingTotal / ratingCount;
        return true;
    }

    public int getDriverId() {
        return driverId;
    }

    public String getName() {
        return name;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public double getRating() {
        return rating;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public boolean isAvailable() {
        return available;
    }
}
