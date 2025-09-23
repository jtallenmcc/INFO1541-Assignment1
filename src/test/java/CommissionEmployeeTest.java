import EmployeeObjects.CommissionEmployee;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CommissionEmployeeTest {
    CommissionEmployee emp = new CommissionEmployee("Clint", "Barton",
            6847, "Sales", "Customer Representative", .0265);

    //Test that increaseSales() only adds positive numbers
    @Test
    void testIncreaseSales() {
        double num1 = 50.0;
        double num2 = -60.0;
        double num3 = 100.0;
        double total = num1 + num3; //only include positive numbers
        emp.increaseSales(num1);
        emp.increaseSales(num2);
        emp.increaseSales(num3);
        assertEquals(total, emp.getSales());
    }
}