import java.util.*;
class test1{
    public static void main(String[] args) {
       Set<Integer> s = new LinkedHashSet<>(Arrays.asList(10, 20, 30));
        Iterator<Integer> itr = s.iterator();
while (itr.hasNext()) {
 System.out.println(itr.next());
}
    }
}