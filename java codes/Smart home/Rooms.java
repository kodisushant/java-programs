import java.util.*;
public class Rooms {
    String name;
    List<Devices> devices = new ArrayList<Devices>();

    Rooms(String name){
        this.name = name;
        System.out.println("Room created: " + name);
    }

    void addDevice(Devices device){
        devices.add(device);
        System.out.println("Device added to the room");
    }

    void removeDevice(Devices device){
        devices.remove(device);
        System.out.println("Device removed from the room");
    }

    void FindDevice(int deviceId){
        for(Devices device : devices){
            if(device.deviceId == deviceId){
                System.out.println("Device found: " + device.deviceName);
                return;
            }
        }
        System.out.println("Device not found");
    }

    void TotalPowerConsumption(){
        double totalPowerConsumption = 0;
        for(Devices device : devices){
            totalPowerConsumption += device.powerConsumption;
        }
        System.out.println("Total power consumption of the room: " + totalPowerConsumption);
    }

    void DisplayDevices(){
        System.out.println("Devices in the room:");
        for(Devices device : devices){
            System.out.println("Device ID: " + device.deviceId + ", Device Name: " + device.deviceName);
        }
    }
}
