package com.giki.ems;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import org.junit.Test;

public class EmployeeTest {

    private static final double DELTA = 0.001;

    @Test
    public void annualSalaryIsTwelveTimesMonthly() {
        assertEquals(960_000, new Employee("Ali", 80_000).calculateAnnualSalary(), DELTA);
    }

    @Test
    public void bonusIsTenPercentBelowThreshold() {
        assertEquals(8_000, new Employee("Ali", 80_000).calculateBonus(), DELTA);
    }

    @Test
    public void bonusIsTenPercentJustBelowThreshold() {
        assertEquals(9_999.9, new Employee("Ali", 99_999).calculateBonus(), DELTA);
    }

    @Test
    public void bonusIsFifteenPercentAtThreshold() {
        assertEquals(15_000, new Employee("Sara", 100_000).calculateBonus(), DELTA);
    }

    @Test
    public void bonusIsFifteenPercentAboveThreshold() {
        assertEquals(22_500, new Employee("Sara", 150_000).calculateBonus(), DELTA);
    }

    @Test
    public void negativeSalaryIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("Ali", -1));
    }

    @Test
    public void zeroSalaryIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("Ali", 0));
    }

    @Test
    public void nonNumericSalaryIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("Ali", Double.NaN));
        assertThrows(IllegalArgumentException.class,
                () -> new Employee("Ali", Double.POSITIVE_INFINITY));
    }
}
