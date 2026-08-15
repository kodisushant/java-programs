class car {
    int speed; 
    String brand ; 
    String model; 
    void accelerate(){
        speed += 10 ; 
    }
    void brake(){
        speed = 0 ; 
    }
    void display(){
        System.out.println(model+brand+speed);
    }
    public static void main(String[] args){
        // System.out.println("Hello world"); 
        car c = new car(); 
        c.brand = "tata"; 
        c.speed = 100; 
        c.model = "punch"; 
        // c.wheels = 4;
        System.out.println(c.brand);
        System.out.println(c.speed);
        System.out.println(c.model);
        c.display();
    }
}