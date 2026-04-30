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
 * Concrete beverage representing Black Tea.
 */
public class BlackTea extends Beverage {

    @Override
    public String getDescription() {
        return "Black Tea";
    }

    @Override
    public double cost() {
        return 2.00;
    }
}