import java.time.LocalTime;
class CodingBootcamp extends Offering {
    private String programmingLanguage;
    private String kitModel;

    public CodingBootcamp(String id, String title, String provider, double baseFeePerSeat, int availableSeats,
LocalTime startTime, String programmingLanguage, String kitModel) {
        super(id, title, provider, baseFeePerSeat, availableSeats, startTime);
        this.programmingLanguage = programmingLanguage;
        this.kitModel = kitModel;
    }

    @Override
    public void register() {
        System.out.println("registering for coding boot camp");
    }

    @Override
    public void cancel() {
        System.out.println("canceling coding bootcamp  ");
    }

    @Override
    public void joinRemoteSession() {
        System.out.println("joining coding bootcamp remote session");
    }
}