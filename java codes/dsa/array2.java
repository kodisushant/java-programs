import java.util.*;
public class array2 {
    public static void main(String[] args) {
        int n; 
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        n = sc.nextInt();
        int a[] = new int[n];
        for(int i=0;i<n;i++){
            a[i] = sc.nextInt();
        }
        System.out.println("Elements in the array are:");
        for(int i=0;i<n;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println(Arrays.toString(a));
    }
}
