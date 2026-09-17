public class Devices {
 boolean switchOn;
    int deviceId;
    String deviceName;
    double powerConsumption;

    Devices(int deviceId, String deviceName, double powerConsumption){
        this.deviceId = deviceId;
        this.deviceName = deviceName;
        this.powerConsumption = powerConsumption;
    }

    void turnOn(){
        if(switchOn){
            System.out.println("Device is already ON");
        } else {
            System.out.println("Device is now ON");
        }
        switchOn = true;
    }
    void turnOff(){
        if(!switchOn){
            System.out.println("Device is already OFF");
        } else {
            System.out.println("Device is now OFF");
        }
        switchOn = false;
    }
    void status(){
        if(switchOn){
            System.out.println("Device is ON");
        }else{
            System.out.println("Device is OFF");
        }
    }
    void checkPowerConsumption(){
        System.out.println("Power consumption is being checked");
        System.out.println("Power consumption: " + powerConsumption);
    }   
}
