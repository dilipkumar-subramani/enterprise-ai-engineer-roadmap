package main.java.learning.Collections;

import java.util.Comparator;
import java.util.List;

public class SecondHighestSalary {


    public  static  void TwoPassSolution() {
        var employees = getEmployees();

        var maxEmployee = employees.stream()
                .max(Comparator.comparingDouble(Employee::salary))
                .orElseThrow();

        var secondHighestEmployee = employees.stream()
                .filter(employee -> employee.salary() < maxEmployee.salary())
                .max(Comparator.comparingDouble(Employee::salary));

        System.out.println(secondHighestEmployee);

    }

    public  static void onePassSolution(){
        var employees = getEmployees();
        Employee highest = null;
        Employee secondHighest = null;

        for (Employee emp: employees){
            if(highest == null || emp.salary() > highest.salary()){
                secondHighest = highest;
                highest = emp;
            } else if(secondHighest == null || (emp.salary() > secondHighest.salary() && emp.salary() < highest.salary())){
                secondHighest = emp;
            }
        }
        System.out.println("One Pass Solution : " + secondHighest);
    }

    public static void sortedSolution(){
        var employees = getEmployees();
        var secondHighest = employees.stream()
                            .sorted(Comparator.comparingDouble(Employee::salary)
                                    .reversed())
                .skip(1)
                .findFirst();
        System.out.println("Sorted : "+secondHighest);
    }

    private static List<Employee> getEmployees() {
        return List.of(
                new Employee(1, "Dilip", "IT", 50000, true),
                new Employee(2, "Raj", "HR", 70000, false),
                new Employee(3, "Anu", "IT", 60000, true),
                new Employee(4, "John", "Finance", 90000, true),
                new Employee(5, "Mary", "HR", 80000, true));
    }
}

record Employee(
        int id,
        String name,
        String department,
        double salary,
        boolean active
) {}



