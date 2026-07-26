package com.example.demo;

<<<<<<< HEAD
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import java.util.stream.Collectors;

public class Practice6 {


    public static void main(String[] args) {

        List<Transaction> transactions = List.of(
                new Transaction(1, "Raj", "Electronics", 5000),
                new Transaction(2, "Raj", "Books", 1500),
                new Transaction(3, "Amit", "Electronics", 8000),
                new Transaction(4, "Raj", "Electronics", 3000),
                new Transaction(5, "Amit", "Books", 2000),
                new Transaction(6, "Neha", "Books", 4000),
                new Transaction(7, "Neha", "Electronics", 6000)
        );

//        Group by Customer
//        Inside each customer, group by Category
//        Sum all transaction amounts

//       expected output =  {
//            Raj = {
//                    Electronics = 8000,
//                    Books = 1500
//            },
//                    Amit = {
//                            Electronics = 8000,
//                            Books = 2000
//                    },
//                    Neha = {
//                            Electronics = 6000,
//                            Books = 4000
//                    }
//        }


        Map<String, Map<String, Double>> collect = transactions.stream().collect(
                Collectors.groupingBy(Transaction::getCustomer,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                transactions1 ->
                                        transactions1.stream().collect(
                                                Collectors.groupingBy(
                                                        Transaction::getCategory,
                                                        Collectors.summingDouble(Transaction::getAmount)
                                                )
                                        )
                        )
                )
        );



       // Interviewer's Follow-up

//        Now I'm increasing the difficulty.  Suppose the requirement changes. Instead of
//        Map<Customer, Map<Category, Double>> to Map<Customer, Map<Category,Optional<Transaction>>>


        Map<String, Map<String, Optional<Transaction>>> collect1 = transactions.stream().collect(
                Collectors.groupingBy(Transaction::getCustomer,
                        Collectors.groupingBy(
                                Transaction::getCategory,
                                Collectors.collectingAndThen(
                                        Collectors.toList(),
                                        transactions1 -> transactions1.stream().max(Comparator.comparingDouble(Transaction::getAmount))
                                )
                        )
                )
        );
        System.out.println(collect1);



    }
}
