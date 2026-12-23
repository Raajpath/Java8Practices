package com.example.demo;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

public class Practice9 {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(1, "Amit", "IT", 80000),
                new Employee(2, "Rahul", "HR", 50000),
                new Employee(3, "Priya", "IT", 90000),
                new Employee(4, "Neha", "Finance", 70000),
                new Employee(5, "Vikash", "HR", 60000),
                new Employee(6, "Sneha", "IT", 95000),
                new Employee(7, "Arjun", "Finance", 75000),
                new Employee(8, "Karan", "IT", 85000),
                new Employee(9, "Paran", "Sales", 95000)

        );

        // Find the Employee with the Highest Salary
       //  Given a list of employees, find the employee who has the highest salary.

        Employee employee = employees.stream().max(Comparator.comparingDouble(Employee::getSalary)).orElse(null);
        System.out.println(employee);

        // Find the employee with second highest distinct salary
        // Requirements:
        //- Duplicate salaries must be considered only once when determining the second-highest salary.
        //- Return any one employee earning the second-highest distinct salary.
        //- If no second-highest distinct salary exists, handle the case appropriately.

        Employee employee1 = employees.stream().map(Employee::getSalary).distinct()
                .sorted(Comparator.reverseOrder()).skip(1).findFirst()
                .flatMap(secondhighestSalary -> employees.stream().filter(e -> e.getSalary() == secondhighestSalary).findFirst()).orElse(null);

        System.out.println(employee1);


//        Given a list of employees, find the employee with the highest salary.
//
//        Requirements:
//        - If two or more employees have the same highest salary, return the employee whose name comes last alphabetically (Z to A).
//        - Salary is the primary criterion.
//        - Name is the secondary criterion.


        Employee employee2 = employees.stream().map(Employee::getSalary).sorted(Comparator.reverseOrder()).findFirst()
                .flatMap(highestSalary -> employees.stream().filter(e -> e.getSalary() == highestSalary).max(Comparator.comparing(Employee::getName))).orElse(null);
        System.out.println(employee2);

        Employee employee3 = employees.stream().max(Comparator.comparingDouble(Employee::getSalary).thenComparing(Comparator.comparing(Employee::getName))).orElse(null);
        System.out.println(employee3);

        // Given a list of employees, find the employee earning the second-highest distinct salary.
        //
        //Requirements:
        //1. Ignore duplicate salaries when determining the second-highest salary.
        //2. If multiple employees earn the second-highest salary, return the employee whose name comes last alphabetically (Z to A).
        //3. Salary is the primary criterion; name is the secondary criterion.

        Employee employee4 = employees.stream().map(Employee::getSalary).distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst()
                .flatMap(secondHighestSalary -> employees.stream().filter(e -> e.getSalary() == secondHighestSalary).max(Comparator.comparing(Employee::getName))).orElse(null);

        System.out.println(employee4);
    }
}
