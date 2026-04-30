package edu.bu.met.cs665.example1;

public class Sugar extends CondimentDecorator {

    private int units;
    private static final int MAX_UNITS = 3;
    private static final double UNIT_PRICE = 0.50;

    public Sugar(Beverage beverage, int units) {
        if (units > MAX_UNITS) {
            throw new IllegalArgumentException("Max sugar units is 3");
        }
        this.beverage = beverage;
        this.units = units;
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Sugar(" + units + ")";
    }

    @Override
    public double cost() {
        return beverage.cost() + (units * UNIT_PRICE);
    }
}
