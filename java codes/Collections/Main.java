/**
 * greet
 */
@FunctionalInterface 
interface Greet {
    void sayHello();
    
}

public class Main {
    public static void main(String[] args) {
        Greet g = ()->{
            System.out.println("hello Kmit");
        };
        g.sayHello();
    }
}
