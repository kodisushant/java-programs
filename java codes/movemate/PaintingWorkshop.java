import java.time.LocalTime;
class PaintingWorkshop extends Offering {
    private String technique;

    public PaintingWorkshop(String id, String title, String provider, double baseFeePerSeat, int availableSeats,
LocalTime startTime, String technique) {
        super(id, title, provider, baseFeePerSeat, availableSeats, startTime);
        this.technique = technique;
    }

    @Override
    public void register() {
        System.out.println("registering for painting workshop");
    }

    @Override
    public void cancel() {
        System.out.println("canceling painting workshop");
    }

    @Override
    public void joinRemoteSession() {
        System.out.println("joining painting workshop remote  sesion");
    }
}