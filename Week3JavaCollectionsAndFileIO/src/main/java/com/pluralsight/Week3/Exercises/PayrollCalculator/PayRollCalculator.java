package com.pluralsight.Week3.Exercises.PayrollCalculator;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class PayRollCalculator {
    public static void main(String[] args) {
        try{
            FileReader fileReader = new FileReader("employees.csv");
            BufferedReader bufReader = new BufferedReader(fileReader);
            String input;

            bufReader.readLine(); // throw the first line since it is not information

            while((input = bufReader.readLine()) !=null){
                String[] tokens = input.split("\\|");

                int employeeId = Integer.parseInt(tokens[0]);
                String name = tokens[1];
                double hoursWorked = Double.parseDouble(tokens[2]);
                double payRate = Double.parseDouble(tokens[3]);

                Employee employee = new Employee(employeeId, name, hoursWorked, payRate);
                System.out.printf("Employee ID: %d, Name: %s, Gross Pay: $%.2f%n",
                        employee.getEmployeeId(),
                        employee.getEmployeeName(),
                        employee.getGrossPay());
            }
            bufReader.close();
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}