import java.util.Arrays;
import java.util.Scanner;

public class stringg {
    public static void main(String[] args) {
        String str = "hello work";
        System.out.println(str);
        Scanner sc = new Scanner(System.in);
        // array of strings
        String[] s = new String[4];
        for(int i = 0;i< s.length;i++){
            s[i]=sc.next();
        }
        
        System.out.println(Arrays.toString(s));
        sc.close();
    }
}
