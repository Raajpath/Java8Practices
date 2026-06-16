package com.example.demo;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Practice3 {

    public static void main(String[] args){

        List<Employee2> list = List.of(
                new Employee2("IT", 10000.0),
                new Employee2("IT", 20000.0),
                new Employee2("HR", 15000.0),
                new Employee2("HR", 25000.0),
                new Employee2("Finance", 30000.0)
        );


        // Calculate total salary group by department
        Map<String, Double> collect = list.stream().collect(
                Collectors.groupingBy(
                        Employee2::getDepartmet,
                        Collectors.summingDouble(Employee2::getSalary)
                )
        );

        System.out.println(collect);

        // calculate highest salary group by department

        Map<String, Double> collect1 = list.stream().collect(Collectors.groupingBy(
                Employee2::getDepartmet,
                Collectors.collectingAndThen(
                        Collectors.toList(),
                        employee2s -> employee2s.stream().sorted(Comparator.comparingDouble(Employee2::getSalary).reversed()).findFirst().map(Employee2::getSalary).orElse(null)
                )
        ));

        System.out.println(collect1);


    }


}
