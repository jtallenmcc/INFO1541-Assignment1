package EmployeeObjects;

import EmployeeBlueprints.Employee;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

class TestingAnnotations {
    public static void main(String[] args) throws InvocationTargetException, IllegalAccessException {
        //Arraylist to store employee objects
        List<Employee> employees = new ArrayList<>();
        //Test employees for each class
        HourlyEmployee hourlyEmp = new HourlyEmployee("Tony", "Stark", 5749, "Service", "Lead Service Manager", 32.85);
        SalaryEmployee salaryEmp = new SalaryEmployee("Steve", "Rodgers", 3781, "Sales", "Manager", 64325);
        CommissionEmployee commissionEmp = new CommissionEmployee("Clint", "Barton", 6847, "Sales", "Customer Representative", .0265);
        //Add to employees list for looping though them
        employees.add(hourlyEmp);
        employees.add(salaryEmp);
        employees.add(commissionEmp);

        //Test that the EmployeeType annotation is present for each class
        int i = 0;
        for (Employee employee : employees) {
            if (employee.getClass().isAnnotationPresent(EmployeeType.class)) {
                i++;
            }
        }
        System.out.println("You have " + i + " employee types.");

        //Test that the PayRate field annotation works in HourlyEmployee class
        for(Field field : hourlyEmp.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(PayRate.class)) {
                //Set private field accessible to get value
                field.setAccessible(true);
                //Assign object it returns to new variable and print
                Object payRate = field.get(hourlyEmp);
                System.out.println("Hourly employee pay rate: $" + payRate);
            }
        }

        //Test the WeeklyPayCalculator method annotation works in the HourlyEmployee class
        for (Method method : hourlyEmp.getClass().getDeclaredMethods()) {
            if (method.isAnnotationPresent(WeeklyPayCalculator.class)) {
                //Prints out initial hourly employee weekly pay -- our test has no hours
                System.out.println("Hourly employee weekly pay: $" + method.invoke(hourlyEmp).toString());
            }
        }

        //Test that the PayRate field annotation works in CommissionEmployee class
        for(Field field : commissionEmp.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(PayRate.class)) {
                //Set private field accessible to get value
                field.setAccessible(true);
                //Assign object it returns to new variable and print
                Object payRate = field.get(commissionEmp);
                System.out.println("Commission employee pay rate: $" + payRate);
            }
        }

        //Test the WeeklyPayCalculator method annotation works in the CommissionEmployee class
        for (Method method : commissionEmp.getClass().getDeclaredMethods()) {
            if (method.isAnnotationPresent(WeeklyPayCalculator.class)) {
                //Prints out initial commission employee weekly pay -- our test has no sales
                System.out.println("Commission employee weekly pay: $" + method.invoke(commissionEmp).toString());
            }
        }

        //Test that the PayRate field annotation works in SalaryEmployee class
        for(Field field : salaryEmp.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(PayRate.class)) {
                //Set private field accessible to get value
                field.setAccessible(true);
                //Assign object it returns to new variable and print
                Object payRate = field.get(salaryEmp);
                System.out.println("Salary employee pay rate: $" + payRate);
            }
        }

        //Test the WeeklyPayCalculator method annotation works in the SalaryEmployee class
        for (Method method : salaryEmp.getClass().getDeclaredMethods()) {
            if (method.isAnnotationPresent(WeeklyPayCalculator.class)) {
                System.out.println("Salaried employee weekly pay: $" + method.invoke(salaryEmp).toString());
            }
        }
    }
}
