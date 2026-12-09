class car{
        String company;
        String model;
        boolean isRunning;
        double speed;
        double maxDrivingRange;
        double maxSpeed;

        car(String company, String model,double maxDrivingRange, double maxSpeed){
            this.company = company;
            this.model = model;
            this.isRunning = false;
            this.speed = 0.0;
            this.maxDrivingRange = maxDrivingRange;
            this.maxSpeed = maxSpeed;
        }
        
        void startingCar(){
            isRunning = true;
            speed = 0.0;
        }
        void accelerate(double increment){
            if(isRunning){
                speed += increment;
                if(speed > maxSpeed){
                    speed = maxSpeed;
                    System.out.println("Maximum speed reached: " + maxSpeed + " km/h.");
                }
            }
            else
                System.out.println("Car is not running. Please start the car first.");
        }
        void brake(double decrement){
            if(isRunning){
                speed -= decrement;
                if(speed < 0){
                    speed = 0;
                }
            }
            else
                System.out.println("Car is not running. Please start the car first.");
        }
        void stopppingCar(){
            isRunning = false;
            speed = 0.0;
        }
        void maintainCurrentSpeed(){
            if(isRunning){
                // Maintain current 
                System.out.println("Maintaining current speed of " + speed + " km/h.");    
            }
            else
                System.out.println("Car is not running. Please start the car first.");
        }
}