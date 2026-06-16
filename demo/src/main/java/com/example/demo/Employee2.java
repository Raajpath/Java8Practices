package com.example.demo;

public class Employee2 {

    private String departmet;
    private double salary;

    public Employee2(String departmet, double salary) {
        this.departmet = departmet;
        this.salary = salary;
    }

    public String getDepartmet() {
        return departmet;
    }

    public void setDepartmet(String departmet) {
        this.departmet = departmet;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee2{" +
                "departmet='" + departmet + '\'' +
                ", salary=" + salary +
                '}';
    }
}
