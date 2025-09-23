import EmployeeObjects.SalaryEmployee;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SalaryEmployeeTest {
    SalaryEmployee emp = new SalaryEmployee("Steve", "Rodgers", 3781, "Sales", "Manager", 64325);

    @Test
    void testCalculateWeeklyPay() {
        double empPay = 1237.02;
        assertEquals(empPay, emp.calculateWeeklyPay());
    }

    @Test
    void testHolidayBonus() {
        double empPay = 2164.54;
        assertEquals(empPay, emp.holidayBonus());
    }

}