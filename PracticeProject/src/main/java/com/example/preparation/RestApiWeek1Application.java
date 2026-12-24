package com.example.restapiweek1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@SpringBootApplication
public class RestApiWeek1Application {

    public static void main(String[] args) {
            // Problem 1: Given a list of integers, filter the even numbers.
            List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);
            List<Integer> result = list.stream().filter(i -> i % 2 == 0).collect(Collectors.toList());
            System.out.println(result);

            // Problem 2: Given a list of integers, find the maximum number.
            int maxNumber = list.stream().
                    max(Integer::compare).orElseThrow();
            System.out.println(maxNumber);

            //3. Sort a list of integers in descending order.
        List<Integer> array = Arrays.asList(3, 5, 1, 4,2);
        List<Integer> descOrder = array.stream().
                sorted(Comparator.reverseOrder()).
                collect(Collectors.toList());
        System.out.println(descOrder);

        //4. Find the first non-repeated character in a string.
        String s = "SWISS";
        Optional<Character> firstNonRepeatedCharacter= s.chars().
                mapToObj(c -> (char)c).
                filter(c-> s.indexOf(c) == s.lastIndexOf(c)).
                findFirst();
        System.out.println(firstNonRepeatedCharacter.get());

        //5.Count strings starting with a specific prefix, e.g., “A”.
        List<String> listS = Arrays.asList("Alice", "Bob", "Annie", "Alex", "Charlie");
        long count = listS.stream().
                filter(q-> q.startsWith("A")).count();
        System.out.println(count);





       // SpringApplication.run(RestApiWeek1Application.class, args);
    }

}
