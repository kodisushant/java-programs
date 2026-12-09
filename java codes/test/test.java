import java.io.*;
public class test {
    public static void main(String[] args) throws FileNotFoundException {
        FileReader fr = new FileReader("data.txt");
        System.out.println("File opened");
    }
}