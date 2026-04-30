/**
 * | CS-665       | Software Design & Patterns |
 * |--------------|----------------------------|
 * | Name         | Booker Ngoon               |
 * | Date         | 04/23/2026                 |
 * | Course       | Spring 2026                |
 * | Assignment # | 6                          |
 */
package edu.bu.met.cs665;

import static org.junit.Assert.*;

import edu.bu.met.cs665.example1.*;
import org.junit.Test;

/**
 * Unit tests for beverage system.
 */
public class BeverageTest {

    @Test
    public void testEspressoWithMilkAndSugar() {
        Beverage drink = new Espresso();
        drink = new Milk(drink, 2);
        drink = new Sugar(drink, 1);

        assertEquals(2.50 + 1.0 + 0.5, drink.cost(), 0.01);
    }

    @Test
    public void testBlackTeaNoCondiments() {
        Beverage drink = new BlackTea();
        assertEquals(2.00, drink.cost(), 0.01);
    }

    @Test
    public void testInvalidMilkUnits() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Milk(new Espresso(), 5);
        });
    }
}