package edu.bu.met.cs665.example1;

public class GreenTea extends Tea {

    @Override
    public String getDescription() {
        return "Green Tea";
    }

    @Override
    public double cost() {
        return 2.00;
    }
}
