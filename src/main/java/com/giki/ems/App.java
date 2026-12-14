package com.giki.ems;

import java.util.List;

public class App {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee("Ali", 80_000),
                new Employee("Sara", 150_000));

        for (Employee employee : employees) {
            System.out.printf("%s | Monthly: Rs. %,.2f | Annual: Rs. %,.2f | Bonus: Rs. %,.2f%n",
                    employee.getName(),
                    employee.getMonthlySalary(),
                    employee.calculateAnnualSalary(),
                    employee.calculateBonus());
        }
    }
}
