package main.java.learning.Collections;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class CollectionSample {
    public static void countEmployeesByDepartment(){
        var employees = getEmployees();

        var employeesCount = employees.stream()
                .collect(Collectors.groupingBy(Employee::department, Collectors.counting()));

        System.out.println(employeesCount);
    }

    public static void sumSalaryByDepartment(){
        var employees = getEmployees();

        var sumSalary = employees.stream()
                .collect(Collectors.groupingBy(Employee::department, Collectors.summingDouble(Employee::salary)));

        System.out.println(sumSalary);

    }

    public static void averageSalaryByDepartment(){
        var employees = getEmployees();

        var averageSalary = employees.stream()
                .collect(Collectors.groupingBy(Employee::department, Collectors.averagingDouble(Employee::salary)));

        System.out.println(averageSalary);

    }

    public static void highestSalaryByDepartment(){
        var employees = getEmployees();

        var highestSalary = employees.stream()
                .collect(Collectors.groupingBy(Employee::department, Collectors.maxBy(Comparator.comparingDouble(Employee::salary))));

        System.out.println(highestSalary);

    }

    public static void employeeNamesByDepartment(){
        var employees = getEmployees();

        var employeeNames = employees.stream()
                .collect(Collectors.groupingBy(Employee::department, Collectors.mapping(Employee::name, Collectors.toList())));

        System.out.println(employeeNames);

    }

    private static List<Employee> getEmployees(){
        return List.of(
                new Employee(1,"Dilip","IT",50000,true),
                new Employee(2,"Raj","HR",70000,false),
                new Employee(3,"Anu","IT",60000,true),
                new Employee(4,"John","Finance",90000,true),
                new Employee(5,"Mary","HR",80000,true)
        );
    }
}
