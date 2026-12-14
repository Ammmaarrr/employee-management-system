package com.giki.ems;

/** An employee with a name and a monthly salary in rupees. */
public class Employee {

    private static final double BONUS_THRESHOLD = 100_000;
    private static final double LOWER_BONUS_RATE = 0.10;
    private static final double HIGHER_BONUS_RATE = 0.12;
    private static final int MONTHS_PER_YEAR = 12;

    private final String name;
    private final double monthlySalary;

    public Employee(String name, double monthlySalary) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be empty");
        }
        if (!Double.isFinite(monthlySalary) || monthlySalary <= 0) {
            throw new IllegalArgumentException("Monthly salary must be a positive number");
        }
        this.name = name;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public double calculateAnnualSalary() {
        return monthlySalary * MONTHS_PER_YEAR;
    }

    /** 10% of monthly salary below Rs. 100,000; 15% at Rs. 100,000 or more. */
    public double calculateBonus() {
        double rate = monthlySalary < BONUS_THRESHOLD ? LOWER_BONUS_RATE : HIGHER_BONUS_RATE;
        return monthlySalary * rate;
    }
}
