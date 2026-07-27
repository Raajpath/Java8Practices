package com.example.demo;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Practice7 {

    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee(1, "Raj", "IT", 90000),
                new Employee(2, "Amit", "IT", 70000),
                new Employee(3, "Neha", "HR", 85000),
                new Employee(4, "Priya", "HR", 60000),
                new Employee(5, "John", "Finance", 95000),
                new Employee(6, "David", "Finance", 75000)
        );

//        For each department:
//        Keep only employees whose salary is at least 80,000.
//        Return only their names.
//        Use Streams only.
//                Do not create an intermediate list and stream it again.
//                Try to solve it using downstream collectors (mapping(), filtering(), etc.).

//        {
//            IT = [Raj],
//            HR = [Neha],
//            Finance = [John]
//        }


        Map<String, List<String>> collect = employees.stream().filter(e -> e.getSalary() >= 80000).collect(
                Collectors.groupingBy(Employee::getDepartment,
                    Collectors.mapping(Employee::getName,Collectors.toList())
                )
        );

        System.out.println(collect);


    }

}
