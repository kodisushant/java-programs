import java.util.ArrayList;
import java.util.List;

public class VehicleSearchService {
    private List<Vehicle> allVehicles;

    public VehicleSearchService() {
        this.allVehicles = new ArrayList<>();
    }

    public void registerVehicle(Vehicle vehicle) {
        allVehicles.add(vehicle);
    }

    // searchVehicle(String location, String vehicleType) : Vehicle[]
    public Vehicle[] searchVehicle(String location, String vehicleType) {
        List<Vehicle> result = new ArrayList<>();
        for (Vehicle v : allVehicles) {
            boolean locationMatch = v.getCurrentLocation().equalsIgnoreCase(location);
            boolean typeMatch = (vehicleType == null) || v.getVehicleType().equalsIgnoreCase(vehicleType);
            if (locationMatch && typeMatch && v.isAvailable()) {
                result.add(v);
            }
        }
        return result.toArray(new Vehicle[0]);
    }
}
