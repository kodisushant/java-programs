import java.util.Arrays;
import java.util.Scanner;

public class arrays {
    public static void main(String[] args) {
        // int[] roll = new int[5];
        int roll[] = {1,2,3,4,5};
        char c = '\0';
        Scanner sc = new Scanner(System.in);
        int hello[] = new int[5];
        for(int i = 0 ; i<5 ; i++){
            hello[i]=sc.nextInt();
        }
        System.out.println(Arrays.toString(hello));
    }
}
