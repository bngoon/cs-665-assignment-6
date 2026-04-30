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
 * Abstract decorator that wraps a Beverage.
 * Allows condiments to extend behavior at runtime.
 */
public abstract class CondimentDecorator extends Beverage {

    protected Beverage beverage;
}