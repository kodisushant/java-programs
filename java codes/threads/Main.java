public class Main {
   

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            int n = 1;
            while (n<=10) {
                System.out.println(n);
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                n++;
            }
        }); 

        Thread t2 = new Thread(() -> {
            int n = 10;
            while (n>=0) {
                System.out.println(n);
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                 n--;
            }
        });

        t1.start();
        t2.start();
    }
}