class Thread1 implements Runnable {
    @Override
    public void run() {
        prime();
        prime();
        prime();
    }
    void prime(){
        for (int i = 2; i <= 100; i++) { // Start at 2, as 0 and 1 are not prime
            int count = 0;
            for (int j = 1; j <= i; j++) { // Start at 1 to avoid division by zero
                if (i % j == 0) {
                    count++;
                }
            }
            if (count == 2) {
                System.out.println(i + " is Prime Thread " + Thread.currentThread().getName());
            }
        }
    }

}
class Thread2 implements Runnable {
    @Override
    public void run() {
        multiple3();
        multiple3();
    }
    void multiple3(){
        for (int i = 1; i <= 100; i++) {
            if(i%3==0){
                System.out.println(i + " is multiple of 3 " + Thread.currentThread().getName());
            }
        }
    }
}
public class Practice1 {
    public static void main(String[] args) {
        Thread1 task = new Thread1();
        Thread t1 = new Thread(task);
        Thread2 task2 = new Thread2();
        Thread t2 = new Thread(task2);// Pass the Runnable object to a Thread
        t1.start();
        t2.start();// Start the thread
    }
} 