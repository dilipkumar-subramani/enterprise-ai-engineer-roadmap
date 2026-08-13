package main.java.learning.functional;

import java.util.List;
import java.util.function.Predicate;

public class PredicateExample {
    public static void main(String[] args){
        Predicate<String> isLong = s -> s.length() > 5;

        System.out.println(isLong.test("Java"));
        System.out.println(isLong.test("SpringBoot"));

        //Now the important part: Predicate + Stream
        // Predicate<T> takes T and returns boolean.
        // Commonly used with Stream.filter()
        List<String> names = List.of(
                "Dilip",
                "Raj",
                "SpringBoot",
                "Java",
                "Microservices"
        );

      names.stream()
                .filter(isLong)
                .forEach(System.out::println);

    }
}
