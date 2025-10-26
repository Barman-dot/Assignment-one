/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author CLICK
 */

public class Employee {
    private int employee_id;
    private String employee_name;
    private double employee_salary;

    public int getEmployee_id() {
        return employee_id;
    }

    public void setEmployee_id(int employee_id) {
        this.employee_id = employee_id;
    }

    public String getEmployee_name() {
        return employee_name;
    }

    public void setEmployee_name(String employee_name) {
        this.employee_name = employee_name;
    }

    public String getEmployee_salary() {
        return "Salary: $" + employee_salary;
    }

    public void setEmployee_salary(double employee_salary) {
        this.employee_salary = employee_salary;
    }

    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.setEmployee_id(101);
        emp.setEmployee_name("Kaushik");
        emp.setEmployee_salary(45000);

        System.out.println("ID: " + emp.getEmployee_id());
        System.out.println("Name: " + emp.getEmployee_name());
        System.out.println(emp.getEmployee_salary());
    }
}
