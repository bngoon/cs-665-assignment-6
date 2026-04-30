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
 * Creates beverages and applies condiments.
 */
public class BeverageMachine {

    /**
     * @param milk milk units
     * @param sugar sugar units
     * @return brewed Espresso
     */
    public Beverage brewEspresso(int milk, int sugar) {
        Beverage drink = new Espresso();
        return applyCondiments(drink, milk, sugar);
    }

    /**
     * Applies decorators to a beverage.
     */
    private Beverage applyCondiments(Beverage drink, int milk, int sugar) {
        if (milk > 0) {
            drink = new Milk(drink, milk);
        }
        if (sugar > 0) {
            drink = new Sugar(drink, sugar);
        }
        return drink;
    }
}