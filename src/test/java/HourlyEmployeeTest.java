import EmployeeObjects.HourlyEmployee;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HourlyEmployeeTest {

    HourlyEmployee emp = new HourlyEmployee("Tony", "Stark", 5749,
            "Service", "Lead Service Manager", 32.85);

    //Add hours twice to initial 0.0 and test correct total after each
    @Test
    void testPosIncreaseHours() {
        double newHours = 9.0;
        double addedHours = 5.0;
        double totalHours = newHours + addedHours;
        emp.increaseHours(newHours);
        assertEquals(newHours,emp.getHoursWorked());
        emp.increaseHours(addedHours);
        assertEquals(totalHours, emp.getHoursWorked());
    }

    //Tests that we cannot subtract from initial 0.0 or existing hours
    @Test
    void testNegIncreaseHours() {
        double newHours = -9.0;
        double addedHours = 9.0;
        double subtractedHours = -1.0;
        double totalHours = addedHours + subtractedHours;
        emp.increaseHours(newHours);
        assertNotEquals(newHours,emp.getHoursWorked());
        emp.increaseHours(addedHours);
        emp.increaseHours(subtractedHours);
        assertNotEquals(totalHours, emp.getHoursWorked());
    }

    //Tests that the rounded 5% increase on 32.85 wage set in test employee is 34.49
    @Test
    void testAnnualRaise() {
        double newWage = 34.49;
        emp.annualRaise();
        assertEquals(newWage,emp.getWage());
    }

    //Tests that calculateWeeklyPay() works for hours that don't include overtime
    @Test
    void calculateWeeklyPay(){
        int hours = 35;
        double weeklyPay = 1149.75;
        emp.increaseHours(hours);
        assertEquals(weeklyPay,emp.calculateWeeklyPay());
    }

    //Tests that calculateWeeklyPay() works for hours including overtime
    @Test
    void calculateWeeklyPayOT(){
        int hours = 45;
        double weeklyPay = 1560.38;
        emp.increaseHours(hours);
        assertEquals(weeklyPay,emp.calculateWeeklyPay());
    }
}
