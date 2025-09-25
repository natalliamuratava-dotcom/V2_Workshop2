package org.example;

import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Employee employee = new Employee("Luka", LocalDate.of(1990, 1, 1), 3000);
        Customer customer = new Customer("Eva", LocalDate.of(1995, 12, 25));
        Product product = new Product("Choklad");

        System.out.println(employee.getName() + " " + employee.getDateOfBirth().toString() + " " +  employee.getSalary() + " " + employee.getEmployeeId());
        System.out.println(customer.getName() + " " + customer.getDateOfBirth().toString());
        System.out.println(product.getName());

        Person customer1 = new Customer ("Jonathan", LocalDate.of(1991, 1,1));
        Customer customer2 = new Customer ("Lukas", LocalDate.of(1990, 12,12));

        System.out.println(customer1.getName());
        System.out.println(customer2.getName() + " " + customer2.getCheckoutCart());

        customer.introducePerson();
        employee.introducePerson();
        customer1.introducePerson();

        System.out.println("Hello World");



    }
}