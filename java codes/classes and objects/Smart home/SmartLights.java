class SmartLights extends Devices{
    int brightnessLevel;
    int maxBrightness=100;
    int minBrightness=0;
    String color="white";

    SmartLights(int deviceId, String deviceName, double powerConsumption, int brightnessLevel){
        super(deviceId, deviceName, powerConsumption);
        this.brightnessLevel = brightnessLevel;
    }

    void turnOn(int claps){
        if(claps == 2){
            if(switchOn){
                System.out.println("Device is already ON");
            } else {
                System.out.println("Device is now ON");
            }
            switchOn = true;
        }else{
            System.out.println("Invalid number of claps. Device remains OFF");
        }
    }

    void turnOff(int claps){
        if(claps == 2){
            if(!switchOn){
                System.out.println("Device is already OFF");
            } else {
                System.out.println("Device is now OFF");
            }
            switchOn = false;
        }else{
            System.out.println("Invalid number of claps. Device remains ON");
        }
    }

    void checkBrightnessLevel(){
        
        System.out.println("Brightness level is: " + brightnessLevel);
    }

    void ChangeBrightnessLevel(int newBrightnessLevel){
        brightnessLevel = newBrightnessLevel;
        if(brightnessLevel>maxBrightness){
            System.out.println("Brightness level is above maximum limit. Setting to maximum limit.");
            brightnessLevel=maxBrightness;
        }
        else if(brightnessLevel<minBrightness){
            System.out.println("Brightness level is below minimum limit. Setting to minimum limit.");
            brightnessLevel=minBrightness;
        }
        System.out.println("Brightness level changed to: " + brightnessLevel);
    }
    void IncreaseBrightnessLevel(int increment){
        brightnessLevel += increment;
        if(brightnessLevel>maxBrightness){
            System.out.println("Brightness level is above maximum limit. Setting to maximum limit.");
            brightnessLevel=maxBrightness;
        }
        else if(brightnessLevel<minBrightness){
            System.out.println("Brightness level is below minimum limit. Setting to minimum limit.");
            brightnessLevel=minBrightness;
        }
        System.out.println("Brightness level increased to: " + brightnessLevel);
    }
    void DecreaseBrightnessLevel(int decrement){
        brightnessLevel -= decrement;
        if(brightnessLevel<minBrightness){
            System.out.println("Brightness level is below minimum limit. Setting to minimum limit.");
            brightnessLevel=minBrightness;
        }
        System.out.println("Brightness level decreased to: " + brightnessLevel);
    }

    void ChangeColor(String color){
        this.color = color;
    }


}