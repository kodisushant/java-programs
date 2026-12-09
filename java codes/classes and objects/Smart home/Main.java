public class Main {
    public static void main(String[] args) {
        Customer rahul = new Customer("Rahul");

        SmartHome greenVilla = new SmartHome("Green Villa");
        rahul.registerHome(greenVilla);

        Rooms livingRoom = new Rooms("Living Room");
        Rooms bedroom = new Rooms("Bedroom");
        Rooms kitchen = new Rooms("Kitchen");

        greenVilla.addRoom(livingRoom);
        greenVilla.addRoom(bedroom);
        greenVilla.addRoom(kitchen);

        Devices mainLight =
            new SmartLights(101, "Main Light", 60, 0);

        Devices livingRoomAc =
            new SmartAirConditionor(102, "Living Room AC", 1500, 24, "Cool");

        Devices ceilingFan =
            new SmartFan(103, "Ceiling Fan", 75, 1);

        Devices bedroomLight =
            new SmartLights(201, "Bedroom Light", 60, 0);

        Devices bedroomAc =
            new SmartAirConditionor(202, "Bedroom AC", 1500, 24, "Cool");

        Devices kitchenLight =
            new SmartLights(301, "Kitchen Light", 60, 0);

        livingRoom.addDevice(mainLight);
        livingRoom.addDevice(livingRoomAc);
        livingRoom.addDevice(ceilingFan);
        bedroom.addDevice(bedroomLight);
        bedroom.addDevice(bedroomAc);
        kitchen.addDevice(kitchenLight);

        System.out.println("\n--- Controlling Living Room Devices ---");
        mainLight.turnOn();
        ((SmartLights) mainLight).ChangeBrightnessLevel(70);

        livingRoomAc.turnOn();
        ((SmartAirConditionor) livingRoomAc).ChangeTemperature(22);
        ((SmartAirConditionor) livingRoomAc).ChangeMode("Cool");

        ceilingFan.turnOn();
        ((SmartFan) ceilingFan).ChangeSpeedLevel(3);

        System.out.println("\n--- Living Room Devices ---");
        livingRoom.DisplayDevices();

        System.out.println("\n--- Searching for Device 102 ---");
        livingRoom.FindDevice(102);

        System.out.println("\n--- Living Room Power Consumption ---");
        livingRoom.TotalPowerConsumption();

        System.out.println("\n--- Moving Ceiling Fan to Bedroom ---");
        livingRoom.removeDevice(ceilingFan);
        bedroom.addDevice(ceilingFan);

        System.out.println("\nLiving Room after moving the fan:");
        livingRoom.DisplayDevices();
        System.out.println("Bedroom after moving the fan:");
        bedroom.DisplayDevices();

        System.out.println("\n--- Complete Home Power Consumption ---");
        greenVilla.CalculateTotalPowerConsumption();

        System.out.println("\n--- Emergency Shutdown ---");
        greenVilla.EmergencyShutdown();

        System.out.println("\n--- Device Status After Emergency Shutdown ---");
        greenVilla.DisplayDeviceStatuses();
    }
}