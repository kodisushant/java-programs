/*
2. Word, Line and Character Counter

Write a Java program to read a text file named `notes.txt` using `FileReader` and `BufferedReader`. Calculate and display the total number of lines, words, and characters present in the file. */
import java.io.*; 
import java.util.*;
public class FileContentCounter {
    public static void main(String[] args) throws IOException {
        int charCount = 0 , lineCount = 0 , wordCount = 0 ; 
        File f = new File("feedback.txt"); 
        FileReader fr = new FileReader(f); 

        int out = fr.read(); 
        while (out != -1) {
            charCount++; 
            if((char)out == '\n')
                lineCount++;
            if((char)out == ' ' || (char)out == '.' ||(char)out == '\n' )
                wordCount++;
            out = fr.read();
        }
        fr.close();
        System.out.println("Words: "+wordCount);
        System.out.println("Lines: "+lineCount);
        System.out.println("Chars: "+charCount);
    }



}
