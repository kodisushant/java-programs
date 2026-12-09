import java.util.*;
class SmartHome{
    String name;
    List<Rooms> rooms = new ArrayList<Rooms>();
    double area;
    double colony;

    SmartHome(String name){
        this.name = name;
        System.out.println("Smart home created: " + name);
    }

    void addRoom(Rooms room){
        rooms.add(room);
        System.out.println("Room added to the smart home");
    }

    void CalculateTotalPowerConsumption(){
        double totalPowerConsumption = 0;
        for(Rooms room : rooms){
            for(Devices device : room.devices){
                if(device.switchOn){
                    totalPowerConsumption += device.powerConsumption;
                }
            }
        }
        System.out.println("Total power consumption of the smart home: " + totalPowerConsumption);
    }

    void DisplayDevices(){
        for(Rooms room : rooms){
            System.out.println("Devices in " + room.name + ":");
            room.DisplayDevices();
        }
    }

    void EmergencyShutdown(){
        for(Rooms room : rooms){
            for(Devices device : room.devices){
                device.turnOff();
            }
        }
    }

    void DisplayDeviceStatuses(){
        for(Rooms room : rooms){
            System.out.println("Status of devices in " + room.name + ":");
            for(Devices device : room.devices){
                System.out.print(device.deviceName + ": ");
                device.status();
            }
        }
    }

}

