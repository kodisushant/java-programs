class SmartFan extends Devices{
    int speedLevel;

    SmartFan(int deviceId, String deviceName, double powerConsumption, int speedLevel){
        super(deviceId, deviceName, powerConsumption);
        this.speedLevel = speedLevel;
    }

    void checkSpeedLevel(){
        System.out.println("Speed level is: " + speedLevel);
    }

    void ChangeSpeedLevel(int newSpeedLevel){
        speedLevel = newSpeedLevel;
        System.out.println("Speed level changed to: " + speedLevel);
    }
}