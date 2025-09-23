import EmployeeObjects.SalaryEmployee;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SalaryEmployeeTest {
    SalaryEmployee emp = new SalaryEmployee("Steve", "Rodgers", 3781, "Sales", "Manager", 64325);

    //Tests that weekly pay calculates and rounds correctly
    @Test
    void testCalculateWeeklyPay() {
        double empPay = 1237.02; //Steve's salary divided by 52 and rounded to 2 decimal places
        assertEquals(empPay, emp.calculateWeeklyPay());
    }

    @Test
    void testHolidayBonus() {
        double empPay = 2164.54; //Steve's salary * 3.365% and rounded to 2 decimals
        assertEquals(empPay, emp.holidayBonus());
    }

}