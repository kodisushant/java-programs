public class Main {
    public static void main(String[] args) {

        System.out.println("===== 1. Create customer =====");
        Customer rahul = new Customer(501, "Rahul", "9876543210");

        System.out.println("\n===== 2. Create vehicles (cars, bikes, autos) =====");
        VehicleSearchService searchService = new VehicleSearchService();

        Car car1 = new Car("TS09AB1234", "Swift Dzire", "Ameerpet", 20.0, 4, true);
        Car car2 = new Car("TS09AB5678", "Honda City", "Gachibowli", 20.0, 4, true);
        Bike bike1 = new Bike("TS09BK1111", "Activa", "Ameerpet", 10.0, true);
        Auto auto1 = new Auto("TS09AU2222", "Bajaj Auto", "Ameerpet", 15.0, 3);

        searchService.registerVehicle(car1);
        searchService.registerVehicle(car2);
        searchService.registerVehicle(bike1);
        searchService.registerVehicle(auto1);

        System.out.println("Registered: " + car1.getDetails());
        System.out.println("Registered: " + car2.getDetails());
        System.out.println("Registered: " + bike1.getDetails());
        System.out.println("Registered: " + auto1.getDetails());

        System.out.println("\n===== 3. Create driver and associate with vehicle =====");
        Driver ramesh = new Driver(301, "Ramesh", "9000011111", 4.7, "Ameerpet");
        System.out.println("Driver created: " + ramesh.getName() + " (Rating: " + ramesh.getRating() + ")");

        System.out.println("\n===== 4. Search for vehicles available at Ameerpet =====");
        Vehicle[] atAmeerpet = searchService.searchVehicle("Ameerpet", null);
        for (Vehicle v : atAmeerpet) {
            System.out.println(" -> " + v.getDetails());
        }

        System.out.println("\n===== 5. Search specifically for available cars =====");
        Vehicle[] carsAtAmeerpet = searchService.searchVehicle("Ameerpet", "Car");
        for (Vehicle v : carsAtAmeerpet) {
            System.out.println(" -> " + v.getDetails());
        }

        System.out.println("\n===== 6. Rahul selects one car =====");
        Vehicle selectedCar = carsAtAmeerpet[0];
        System.out.println("Selected: " + selectedCar.getDetails());
        selectedCar.verifySafety();

        System.out.println("\n===== 7. Create ride from Ameerpet to Hitech City =====");
        Ride ride1 = rahul.bookRide(selectedCar, "Ameerpet", "Hitech City", 12.0);

        System.out.println("\n===== 8. Assign Ramesh as driver =====");
        ride1.assignDriver(ramesh);

        System.out.println("\n===== 9. Ramesh accepts the ride =====");
        ramesh.acceptRide(ride1);

        System.out.println("\n===== 10. Mark driver and vehicle unavailable (already done on assignment) =====");
        System.out.println("Driver available? " + ramesh.isAvailable());
        System.out.println("Vehicle available? " + selectedCar.isAvailable());

        System.out.println("\n===== 11. Start the ride =====");
        ramesh.startRide(ride1);

        System.out.println("\n===== 12. Update driver location during journey =====");
        ramesh.updateLocation("Kondapur (en route)");
        System.out.println("Driver location: " + ramesh.getCurrentLocation());

        System.out.println("\n===== 13. Calculate fare for 12 km =====");
        double fare = selectedCar.calculateFare(12.0);
        System.out.println("Calculated fare: Rs." + fare);

        System.out.println("\n===== 14. Complete the ride =====");
        ramesh.completeRide(ride1);

        System.out.println("\n===== 15. Driver and vehicle available again =====");
        System.out.println("Driver available? " + ramesh.isAvailable());
        System.out.println("Vehicle available? " + selectedCar.isAvailable());

        System.out.println("\n===== 16. Create payment for the ride =====");
        Payment payment1 = new Payment(ride1, ride1.getFare(), "UPI");
        System.out.println("Payment created, status: " + payment1.getPaymentStatus());

        System.out.println("\n===== 17 & 18. Make payment (UPI) and mark Paid =====");
        payment1.makePayment(240.0, "UPI");
        System.out.println("Payment status: " + payment1.getPaymentStatus());

        System.out.println("\n===== 19. Rahul rates Ramesh 5 =====");
        boolean rated = rahul.rateDriver(ramesh, 5);
        System.out.println("Rating accepted? " + rated + " | New driver rating: " + ramesh.getRating());

        System.out.println("\n===== 20. Display Rahul's ride history =====");
        for (Ride r : rahul.getRideHistory()) {
            System.out.println(" -> " + r.getSummary());
        }

        System.out.println("\n===== 21. Create another ride =====");
        Vehicle[] bikesAtAmeerpet = searchService.searchVehicle("Ameerpet", "Bike");
        Vehicle selectedBike = bikesAtAmeerpet[0];
        Ride ride2 = rahul.bookRide(selectedBike, "Ameerpet", "Kukatpally", 8.0);
        ride2.assignDriver(new Driver(302, "Suresh", "9000022222", 4.5, "Ameerpet"));

        System.out.println("\n===== 22. Cancel the new ride before it starts =====");
        boolean cancelled = ride2.cancelRide();
        System.out.println("Cancellation successful? " + cancelled);

        System.out.println("\n===== 23. Verify driver and vehicle available again =====");
        System.out.println("Vehicle available? " + selectedBike.isAvailable());
        System.out.println("Driver available? " + ride2.getDriver().isAvailable());

        System.out.println("\n===== Bonus: attempt to cancel a completed ride =====");
        boolean cancelCompleted = ride1.cancelRide();
        System.out.println("Cancel completed ride successful? " + cancelCompleted + " (expected false)");

        System.out.println("\n===== Bonus: invalid rating rejected =====");
        boolean badRating = rahul.rateDriver(ramesh, 7);
        System.out.println("Rating of 7 accepted? " + badRating + " (expected false)");

        System.out.println("\n===== Bonus: final Vehicle Registration Number =====");
        System.out.println("selectedCar.getVehicleNumber() = " + selectedCar.getVehicleNumber());
        System.out.println("(vehicleNumber is declared 'final' in Vehicle -> cannot be reassigned after construction)");

        System.out.println("\n===== Bonus: PaymentSecurityConfiguration (final class) =====");
        PaymentSecurityConfiguration secConfig = new PaymentSecurityConfiguration(
                "Razorpay", "GORIDE_MERCHANT_01", "3D_SECURE", 120);
        System.out.println(secConfig);
        System.out.println("(PaymentSecurityConfiguration is declared 'final' -> cannot be extended)");

        System.out.println("\n===== 24. Final ride history after all operations =====");
        for (Ride r : rahul.getRideHistory()) {
            System.out.println(" -> " + r.getSummary());
        }
    }
}
