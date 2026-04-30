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
 * Abstract base class representing a Beverage.
 *
 * <p>This class defines the core behavior that all beverage types must implement.
 * Each concrete beverage (e.g., Espresso, Tea) provides its own description and cost.
 *
 * <p>This class also serves as the base component in the Decorator pattern,
 * allowing additional functionality (such as condiments) to be added dynamically.
 */
public abstract class Beverage {

    /**
     * Returns a description of the beverage.
     *
     * @return a String describing the beverage
     */
    public abstract String getDescription();

    /**
     * Calculates the total cost of the beverage.
     *
     * @return the cost as a double value
     */
    public abstract double cost();
}