import java.util.*;
import java.util.stream.*;
import java.util.function.*;

public class test {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(10, 25, 30, 15, 20, 10);
        List<String> names = Arrays.asList("Ravi", "Anil", "Arun", "Krishna", "Ravi");
        List<String> words = Arrays.asList("java", "python", "spring", "react");

        List<Integer> a = nums.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
        System.out.println(a);

        System.out.println(nums.stream().mapToInt(Integer::intValue).average().orElse(0.0));
        

        System.out.println(names.stream().distinct().collect(Collectors.toList()));

        System.out.println( nums.stream().sorted(Comparator.reverseOrder()).limit(3).collect(Collectors.toList()) );

        System.out.println(names.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList()));

        System.out.println(nums.stream().mapToInt(Integer::intValue).sum());

        System.out.println( nums.stream().mapToInt(Integer::intValue).average().orElse(0.0) );

        List<Integer> b = nums.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).limit(1).collect(Collectors.toList());
        System.out.println(b.get(0));

        System.out.println( names.stream().filter(s-> s.startsWith("A")).count() );

        System.out.println( words.stream().map(String::toUpperCase).collect(Collectors.toList()) );

        System.out.println( words.stream().map(String::length).collect(Collectors.toList()) );

        System.out.println( names.stream().anyMatch(s -> s.equals("Ravi")) );

        System.out.println( nums.stream().allMatch(n -> n>0) );

        System.out.println( names.stream().max(Comparator.comparingInt(String::length)).orElse("") );

        System.out.println( words.stream().collect(Collectors.joining(",")) );

        System.out.println( names.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting())) );

        System.out.println( names.stream().collect(Collectors.groupingBy(s -> s.charAt(0))) );

        System.out.println( nums.stream().collect(Collectors.partitioningBy(s -> s%2 == 0)) );

        System.out.println( words.stream().collect(Collectors.toMap(s->s, String::length)) );

        System.out.println( Stream.of(Arrays.asList(1, 2), Arrays.asList(3, 4)).flatMap(List::stream).collect(Collectors.toList())
 );

    System.out.println(new Random().ints(10, 1, 101).boxed().collect(Collectors.toList())
);
    }
}
