package org.example;

import java.time.LocalDate;
import java.util.ArrayList;

public class Customer extends Person {

    private ArrayList<Product> checkoutCart =  new ArrayList<Product>();
    private static int lastCustomerId = 0;
    private int customerId;

    public  Customer(String name, LocalDate dateOfBirth) {
        super(name, dateOfBirth);
        this.customerId = lastCustomerId;
        ++lastCustomerId;
        secret = 1;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public ArrayList<Product> getCheckoutCart() {
        return checkoutCart;
    }

    public void setCheckoutCart(ArrayList<Product> checkoutCart) {
        this.checkoutCart = checkoutCart;
    }

    @Override
    public void introducePerson(){
        System.out.println(this.lastCustomerId + " " + this.getName() + " " + super.getDateOfBirth());
    }
}
