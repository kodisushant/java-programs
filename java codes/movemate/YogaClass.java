import java.time.LocalTime;
class YogaClass extends Offering {
    private String level;

    public YogaClass(String id, String title, String provider, double baseFeePerSeat, int availableSeats,
LocalTime startTime, String level) {
        super(id, title, provider, baseFeePerSeat, availableSeats, startTime);
        this.level = level;
    }

    @Override
    public void register() {
        System.out.println("registered for yoga class");
    }

    @Override
    public void cancel() {
        System.out.println("canceled yoga class");
    }

    @Override
    public void joinRemoteSession() {
        System.out.println("joining yoga class remote session");
    }
}