package edu.bu.met.cs665.example1;

public class Americano extends Beverage {

    @Override
    public String getDescription() {
        return "Americano";
    }

    @Override
    public double cost() {
        return 2.00;
    }
}
