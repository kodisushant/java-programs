import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<Integer> nums =  Arrays.asList(10, 25, 30, 15, 20, 10);

        // Filter: Get even numbers
        System.out.println("Even numbers: " + nums.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * 2)
                .distinct()
                .sorted()
                .collect(Collectors.toList()));

        // Filter: Get odd numbers
        System.out.println("Odd numbers: " + nums.stream()
                .filter(n -> n % 2 != 0)
                .map(n -> n * 2)
                .distinct()
                .sorted()
                .collect(Collectors.toList()));

        // Filter: Get numbers greater than 20
        System.out.println("Numbers greater than 20: " + nums.stream()
                .filter(n -> n > 20)
                .map(n -> n * 2)
                .distinct()
                .sorted()
                .collect(Collectors.toList()));

        // Transformation: Double the numbers
        System.out.println("Double the numbers: " + nums.stream()
                .map(n -> n * 2)
                .distinct()
                .sorted()
                .collect(Collectors.toList()));

        // Transformation: Square the numbers
        System.out.println("Square the numbers: " + nums.stream()
                .map(n -> n * n)
                .distinct()
                .sorted()
                .collect(Collectors.toList()));

        // Optional distinct: Get distinct numbers
        System.out.println("Distinct numbers: " + nums.stream()
                .distinct()
                .sorted()
                .collect(Collectors.toList()));

        // Optional distinct and sorting: Get distinct numbers in ascending order
        System.out.println("Distinct numbers in ascending order: " + nums.stream()
                .distinct()
                .sorted()
                .collect(Collectors.toList()));

        // Optional distinct and sorting: Get distinct numbers in descending order
        System.out.println("Distinct numbers in descending order: " + nums.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList()));

        // Optional distinct, sorting, and collecting into a list: Get distinct numbers in ascending order
        System.out.println("Distinct numbers in ascending order: " + nums.stream()
                .distinct()
                .sorted()
                .collect(Collectors.toList()));

        // Optional distinct, sorting, and collecting into a list: Get distinct numbers in descending order
        System.out.println("Distinct numbers in descending order: " + nums.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList()));

        // Optional distinct, sorting, and collecting into an integer: Get count of distinct numbers
        System.out.println("Count of distinct numbers: " + nums.stream()
                .distinct()
                .count());

        // Optional distinct, sorting, and collecting into an int: Get sum of distinct numbers
        System.out.println("Sum of distinct numbers: " + nums.stream()
                .distinct()
                .mapToInt(n -> n)
                .sum());

        // Optional distinct, sorting, and collecting into an int: Get max of distinct numbers
        System.out.println("Max of distinct numbers: " + nums.stream()
                .distinct()
                .max(Integer::compare)
                .orElse(0));

        // Optional distinct, sorting, and finding first element
        System.out.println("First distinct number: " + nums.stream()
                .distinct()
                .min(Integer::compare)
                .orElse(0));
    }
}