class SmartAirConditionor extends Devices{
    int temperature;
    String mode;
    boolean EnergySavingMode;

    SmartAirConditionor(int deviceId, String deviceName, double powerConsumption, int temperature, String mode){
        super(deviceId, deviceName, powerConsumption);
        this.temperature = temperature;
        this.mode = mode;
    }

    void checkTemperature(){
        System.out.println("Temperature is: " + temperature);
    }

    void ChangeTemperature(int newTemperature){
        temperature = newTemperature;
        System.out.println("Temperature changed to: " + temperature);
    }

    void ChangeMode(String newMode){
        mode = newMode;
        System.out.println("Mode changed to: " + mode);
    }

    void OnEnergySavingMode(){
        EnergySavingMode = true;
        this.temperature = 24;
        this.powerConsumption -= 50;
        System.out.println("Energy saving mode is ON");
    }
}