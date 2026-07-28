package com.example.demo;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Practice8 {

    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee(1, "Raj", "IT", 90000),
                new Employee(2, "Amit", "IT", 75000),
                new Employee(3, "Neha", "HR", 85000),
                new Employee(4, "Priya", "HR", 60000),
                new Employee(5, "John", "Finance", 95000),
                new Employee(6, "David", "Finance", 78000)
        );

        //Find the average salary of every department.

//        {
//            IT = 82500.0,
//                    HR = 72500.0,
//                    Finance = 86500.0
//        }

        Map<String, Double> collect = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)
                )
        );
        System.out.println(collect);


    }
}
