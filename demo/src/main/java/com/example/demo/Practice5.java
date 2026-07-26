package com.example.demo;

import java.util.*;
import java.util.stream.Collectors;

public class Practice5 {

    public static void main(String[] args){

        List<Employee3> employees = List.of(
                new Employee3(1,"John","IT",70000),
                new Employee3(2,"Alice","HR",50000),
                new Employee3(3,"Bob","IT",65000),
                new Employee3(4,"David","Finance",80000),
                new Employee3(5,"Emma","HR",75000),
                new Employee3(6,"Tom","IT",70000)
        );

        // Return a Map<String, List<String>> where:

        // Key = Department
        // Value = Names of employees
        // Only include employees with salary >= 70000
        // Names should be sorted by salary in descending order.
        // If two employees have the same salary, return list of employee name.

        Map<String,List<String>> collect = employees.stream()
                .collect(Collectors.groupingBy(Employee3::getDepartment,
                        Collectors.collectingAndThen(
                               Collectors.toList(),
                                employeeeList -> {
                                   double maxSalary = employeeeList.stream().mapToDouble(Employee3::getSalary).max().orElse(0);
                                   return  employeeeList.stream().filter(e->e.getSalary()==maxSalary).map(Employee3::getName).toList();
                               }
                                )));

        System.out.println(collect);


    }
}
