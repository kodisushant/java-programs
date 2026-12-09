class FlyingCar extends car{
    boolean isFlying;
    FlyingCar(String company, String model,double maxDrivingRange, double maxSpeed){
        super(company,model,maxDrivingRange, maxSpeed);
        this.isFlying = false;
    }
    void StartingCar(){
        if(!isFlying){
            return;
        }
        else{
            super.startingCar();
        }
    }

    void accelerate(double increment){
        if(isFlying){
            super.accelerate(increment);
        }
        else{
            System.out.println("Car is not flying. Please start the car first.");
        }
    }

    void brake(double decrement){
        if(isFlying){
            super.brake(decrement);
        }
        else{
            System.out.println("Car is not flying. Please start the car first.");
        }
    }

    void stopppingCar(){
        if(isFlying){
            super.stopppingCar();
        }
        else{
            System.out.println("Car is not flying. Please start the car first.");
        }
    }

    void takeOff(){
        if(!isFlying){
            isFlying = true;
            System.out.println("The car is now flying.");
        }
        else{
            System.out.println("The car is already flying.");
        }
    }

    void fly(){
        if(isFlying){
            System.out.println("The car is flying.");
        }
        else{
            System.out.println("The car is not flying. Please take off first.");
        }
    }

    void land(){
        if(isFlying){
            isFlying = false;
            System.out.println("The car has landed.");
        }
        else{
            System.out.println("The car is not flying. Please take off first.");
        }
    }
    
}