import java.time.LocalTime;
import java.util.*;

class OfferingCapabilityManager {
    private List<Offering> offerings;
    private TrainingProvider trainingProvider;

    public OfferingCapabilityManager(List<Offering> offerings, TrainingProvider trainingProvider) {
        this.offerings = offerings;
        this.trainingProvider = trainingProvider;
    }

    public void register(Offering offering) {
        offering.register();
        System.out.println("offering registered: " + offering.getTitle());
    }

    public void cancel(Offering offering) {
        offering.cancel();
        System.out.println("offering canceled: " + offering.getTitle());
    }

    public void joinRemoteSession(Offering offering) {
        offering.joinRemoteSession();
        System.out.println("offering joined remote session: " + offering.getTitle());
    }

    public List<Capability> getCapabilities(Offering offering) {
        return offering.getCapabilities();
    }
}