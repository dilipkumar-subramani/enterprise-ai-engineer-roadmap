package main.java.learning.Collections;

import main.java.learning.DTO.Employee;

import java.util.List;
import java.util.stream.Collectors;

public class GroupBySample {
    public static void doGroupBy(){

        List<Employee> employees = List.of(
                new Employee(1, "Dilip", 50000),
                new Employee(2, "Raj", 70000),
                new Employee(3, "Raj", 90000),
                new Employee(4, "Anu", 60000)
        );

        var groupByName = employees.stream()
                .collect(Collectors.groupingBy(Employee::name));

        System.out.println(groupByName);

        var groupByNameCount = employees.stream()
                .collect(Collectors.groupingBy(Employee::name, Collectors.counting()));

        System.out.println(groupByNameCount);



    }
}
