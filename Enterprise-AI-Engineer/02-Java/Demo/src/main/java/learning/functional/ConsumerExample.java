package main.java.learning.functional;

import java.util.function.Consumer;

public class ConsumerExample {

    public static  void main(String[] args) {
        Consumer<String> printerUsingLambda = s -> System.out.println(s.toUpperCase());
        Consumer<String> printerUsingMethodReference = System.out::println;

        printerUsingLambda.accept("Dilip");
        printerUsingMethodReference.accept("Vamshi");

    }



}
