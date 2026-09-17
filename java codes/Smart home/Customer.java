import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String name;
    private List<SmartHome> homes = new ArrayList<>();

    public Customer(String name) {
        this.name = name;
    }

    public void registerHome(SmartHome home) {
        homes.add(home);
    }
}