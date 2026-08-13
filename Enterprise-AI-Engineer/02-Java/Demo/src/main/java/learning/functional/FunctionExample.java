package main.java.learning.functional;

import java.util.List;
import java.util.function.Function;

public class FunctionExample {
    public static void main(String[] args){
        Function<String ,Integer> getLengthUsingLambda = s -> s.length();
        Function<String ,Integer> getLengthUsingMethodReference =  String::length;

        System.out.println(getLengthUsingMethodReference.apply("Java"));
        System.out.println(getLengthUsingLambda.apply("SpringBoot"));

        List<String> names =
                List.of("Java", "Spring", "AWS");
        //Function getLengthUsingMethodReference
        // + Method Reference
        // + Stream
        // + map
        // + Consumer System.out
        // + forEach
        names.stream()
                .map(getLengthUsingMethodReference)
                .forEach(System.out::println);

        Function<Integer,Integer> doubleValue = n -> n * 2;
        Function<Integer,Integer> addValue = n  -> n + 10;

        Function<Integer,Integer> combined = doubleValue.andThen(addValue);
        Function<Integer,Integer> composed = doubleValue.compose(addValue);

        System.out.println("Combined: first doubleValue then addValue " + combined.apply(10));
        System.out.println("Composed : first addValue then doubleValue" +composed.apply(10));
    }
}
