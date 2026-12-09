import java.time.*;
import java.util.*;

abstract class Offering {
    private String id;
    private String title;
    private String provider;
    private double baseFeePerSeat;
    private int availableSeats;
    private LocalTime startTime;
    private Date startDateTime;
    private List<Capability> capabilities;

    public Offering(String id, String title, String provider, double baseFeePerSeat, int availableSeats, LocalTime
startTime) {
        this.id = id;
        this.title = title;
        this.provider = provider;
        this.baseFeePerSeat = baseFeePerSeat;
        this.availableSeats = availableSeats;
        this.startTime = startTime;
        this.capabilities = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getProvider() {
        return provider;
    }

    public double getBaseFeePerSeat() {
        return baseFeePerSeat;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public Date getStartDateTime() {
        return startDateTime;
    }

    public List<Capability> getCapabilities() {
        return capabilities;
    }

    public abstract void register();

    public abstract void cancel();

    public abstract void joinRemoteSession();
}
