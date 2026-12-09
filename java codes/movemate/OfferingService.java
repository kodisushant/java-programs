import java.time.LocalTime;
import java.util.*;
class OfferingService {
    private OfferingCapabilityManager capabilityManager;
    private BasketManager basketManager;
    private TrainingProvider trainingProvider;

    public OfferingService(OfferingCapabilityManager capabilityManager, BasketManager basketManager,
TrainingProvider trainingProvider) {
        this.capabilityManager = capabilityManager;
        this.basketManager = basketManager;
        this.trainingProvider = trainingProvider;
    }

    public void register(Offering offering) {
        capabilityManager.register(offering);
        basketManager.addBasket(new Basket());
        registration = new Registration(basketManager.getBasket(0), offering);
        registration.addEntry(new BasketEntry(offering, 1));
    }

    public void cancel(Offering offering) {
        capabilityManager.cancel(offering);
        basketManager.removeBasket(0);
    }

    public void joinRemoteSession(Offering offering) {
        capabilityManager.joinRemoteSession(offering);
    }

    public Registration getRegistration() {
        return registration;
    }

    private Registration registration;
}
