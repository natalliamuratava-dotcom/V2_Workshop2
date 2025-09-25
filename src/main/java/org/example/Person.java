package org.example;

import java.time.LocalDate;

public abstract class Person {

    private String name;
    private LocalDate dateOfBirth;
    protected int secret = 8;

    public Person(String name, LocalDate dateOfBirth) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public void introducePerson() {
        System.out.println(this.name + " " + this.dateOfBirth);
    }
}
