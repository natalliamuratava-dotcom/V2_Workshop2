package org.example;

import java.time.LocalDate;

public class Employee extends Person{

    private int salary;
    private static int nextEmployeeId = 0;
    private int employeeId;

    public Employee(String name, LocalDate dateOfBirth, int salary) {
        super(name, dateOfBirth);
        this.salary = salary;
        this.employeeId = nextEmployeeId;
        ++nextEmployeeId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public void introducePerson(){
        System.out.println(this.nextEmployeeId + " " + super.getName() + " " + super.getDateOfBirth() + " " + this.salary);
    }
}
