package main.java.learning.functional;

public class FunctionalInterfaceExample {

    public static void main(String[] args){
        Calculator addUsingMethodReference = Integer::sum;
        Calculator multiplyUsingLambda = (a, b) -> a * b;

        System.out.println(multiplyUsingLambda.calculate(2,5));
        System.out.println(addUsingMethodReference.calculate(2,5));
    }
}

@FunctionalInterface
interface  Calculator {
    int calculate(int a, int b);
}


