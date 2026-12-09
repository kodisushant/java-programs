import java.util.Comparator;

/**
 * InnerTest
 */
@FunctionalInterface 
public interface Square {
    int process(int s);
    
}

// public class Test {
//     public static void main(String[] args) {
//         Comparator c = (Object p , Object p1) -> {
//           String s = (String)p; 
//           String s1 = (String)p1;
//           return  s.length() - s1.length(); 
//         };
//     }
// }

public class InnerTest {

    public static void main(String[] args) {
        Square s = (int i)->{
            if(i%2==0)
                return i*i;
            return i;
        };
    }
}
