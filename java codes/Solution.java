import java.util.*;
import java.io.*;
class Solution{
    public static void main(String []args){
        Scanner in = new Scanner(System.in);
        int t=in.nextInt();
        for(int i=0;i<t;i++){
            int a = in.nextInt();
            int b = in.nextInt();
            int n = in.nextInt();
        // int z=0;
        int sum=0;
        int final_sum=a+b;
       
            for(int j=0;j<n;j++){
                // sum=0;
                // for(int k=2;k<=j*2;k=k*2){
                //     sum=sum+k*b;
                if(j==0){
                   final_sum=a+b;
                   System.out.print(final_sum+" ");
                }
                else{

                    sum=b*(int)Math.pow(2, j);
                    
                    final_sum=final_sum+sum;
                    System.out.print(final_sum+" ");
                }
            }
            System.out.println();
        
        }
    }
}