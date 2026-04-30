/**
 * | CS-665       | Software Design & Patterns |
 * |--------------|----------------------------|
 * | Name         | Booker Ngoon               |
 * | Date         | 04/23/2026                 |
 * | Course       | Spring 2026                |
 * | Assignment # | 6                          |
 */
package edu.bu.met.cs665.example1;

/**
 * Concrete decorator that adds milk to a beverage.
 */
public class Milk extends CondimentDecorator {

    private int units;
    private static final int MAX_UNITS = 3;
    private static final double UNIT_PRICE = 0.50;

    /**
     * @param beverage base beverage
     * @param units number of milk units
     */
    public Milk(Beverage beverage, int units) {
        if (units > MAX_UNITS) {
            throw new IllegalArgumentException("Max milk units is 3");
        }
        this.beverage = beverage;
        this.units = units;
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Milk(" + units + ")";
    }

    @Override
    public double cost() {
        return beverage.cost() + (units * UNIT_PRICE);
    }
}