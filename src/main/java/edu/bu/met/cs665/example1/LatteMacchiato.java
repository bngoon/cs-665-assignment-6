package edu.bu.met.cs665.example1;

public class LatteMacchiato extends Beverage {

    @Override
    public String getDescription() {
        return "Latte Macchiato";
    }

    @Override
    public double cost() {
        return 3.00;
    }
}
