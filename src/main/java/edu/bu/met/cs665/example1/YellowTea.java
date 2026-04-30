package edu.bu.met.cs665.example1;

public class YellowTea extends Tea {

    @Override
    public String getDescription() {
        return "Yellow Tea";
    }

    @Override
    public double cost() {
        return 2.00;
    }
}
