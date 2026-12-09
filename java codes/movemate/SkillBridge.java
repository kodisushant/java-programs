import java.util.*;
import java.time.*;
public class SkillBridge {
    public static void main(String[] args) {
        CodingBootcamp codingBootcamp = new CodingBootcamp("CB001", "Coding Bootcamp", "ABC", 1000, 10,
LocalTime.of(9, 0), "Python", "Python Kit");
        
        YogaClass yogaClass = new YogaClass("YC001", "Yoga Class", "ABC", 200, 10, LocalTime.of(11, 0),
"Beginner");

        TrainingProvider trainingProvider = new TrainingProvider("ABC", "New York", "1234567890");

        OfferingCapabilityManager capabilityManager = new OfferingCapabilityManager(Arrays.asList(codingBootcamp,
 yogaClass), trainingProvider);

        BasketManager basketManager = new BasketManager();

        OfferingService offeringService = new OfferingService(capabilityManager, basketManager, trainingProvider);

        offeringService.register(codingBootcamp);
        // offeringService.register(paintingWorkshop);
        offeringService.register(yogaClass);

        System.out.println("Registration details:");
        System.out.println("basket:" + offeringService.getRegistration().getBasket().getEntries());
        System.out.println("offering:" + offeringService.getRegistration().getOffering().getTitle());
    }
}