package main.java.learning.functional;

import java.util.function.Supplier;

public class SupplierExample {
    public static  void main(String[] args){
        //T get();

        Supplier<String> message = () -> "Hello!!!!";

        System.out.println(message.get());

        Supplier<Double> randomUsingLambda = () -> Math.random();
        Supplier<Double> randomUsingMR = Math::random;

        System.out.println(randomUsingMR.get());
    }
}
