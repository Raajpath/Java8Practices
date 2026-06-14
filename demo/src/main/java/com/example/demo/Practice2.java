package com.example.demo;

import java.util.*;
import java.util.stream.Collectors;

public class Practice2 {
    public static void main(String args[]){
        List<Employee> list = new ArrayList<>();

        list.add(new Employee(101,"Raja","CSE",1000.0));
        list.add(new Employee(102,"Raj","IT",2000.0));
        list.add(new Employee(103,"Rajesh","CSE",3000.0));
        list.add(new Employee(104,"Rohit","IT",4000.0));



        List<Optional<Employee>> optionalList = new ArrayList<>();


        optionalList.add(Optional.of(new Employee(101,"Raja","CSE",1000.0)));
        optionalList.add(Optional.of(new Employee(102,"Raj","IT",2000.0)));
        optionalList.add(Optional.of(new Employee(103,"Rajesh","CSE",3000.0)));
       optionalList.add(Optional.empty());
        optionalList.add(Optional.of(new Employee(104,"Rohit","IT",4000.0)));

        System.out.println(optionalList);

        // Find highest salary grouped by department
        Map<String, Double> collect = list.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)),
                                opt -> opt.get().getSalary()
                        )));

        System.out.println(collect);

        // Find 2nd highest salary grouped by depratment
        Map<String, Double> collect1 = list.stream().collect(Collectors.groupingBy(Employee::getDepartment,
                Collectors.collectingAndThen(
                        Collectors.toList(),
                        employees -> employees.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).skip(1).findFirst().map(e -> e.getSalary()).orElse(null)
                )));

        System.out.println(collect1);


        // Convert optionalList List<Optional<Employee>> to List<Employee>
        // Method-I
        List<Employee> list1 = optionalList.stream().filter(x -> x.isPresent()).map(Optional::get).toList();
        System.out.println(list1);

        // Method -II
        List<Employee> list2 = optionalList.stream().flatMap(x -> x.stream()).toList();
        System.out.println(list2);




    }

}
