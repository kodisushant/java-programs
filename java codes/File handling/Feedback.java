import java.io.*;
import java.util.Scanner;

class Feedback{
    public static void main(String[] args) throws IOException {
        // int count = 0 ; 
        String feedback; 

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter feedback");
        feedback = sc.nextLine();

        File f = new File("feedback.txt");
        
        FileWriter fw = new FileWriter(f,true);
        fw.write(feedback+"\n");
        fw.flush();
        fw.close();

        FileReader fr = new FileReader("feedback.txt");
        int out = fr.read();
        while (out!=-1) {
            
            System.out.print((char)out);
            out = fr.read(); 
        } 

        fr.close();




    }
}