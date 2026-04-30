# Assignment Overview
The goal of this assignment is to review and improve a previous project by identifying areas where the design can be 
strengthened. The focus is on applying object-oriented principles and refactoring techniques to make the code more 
flexible, easier to maintain, and easier to extend.

In this project, the original beverage system was redesigned using the Decorator pattern. This allows condiments to be 
added dynamically at runtime instead of being managed in a single class. The assignment also requires documenting the 
changes, updating the UML diagram, and verifying the new design with unit tests.

# GitHub Repository Link:



Code Improvements

The original design used a CondimentSet to manage milk and sugar. This created tight coupling and made it hard to add new condiments. Condiments were also treated as simple data instead of objects, which limited flexibility. In addition, some classes used inheritance only for reuse (e.g., LatteMacchiato extending Espresso), which did not reflect true relationships. The BeverageMachine also repeated the same logic for adding condiments.

Changes Made

The CondimentSet was removed and replaced with the Decorator pattern. New classes (CondimentDecorator, Milk, Sugar) were added so condiments can wrap a beverage and extend its behavior. All beverages now extend Beverage directly, which simplifies the class hierarchy. A helper method was added to BeverageMachine to reduce duplicate code when applying condiments.

UML and Design Pattern

The updated design uses the Decorator pattern, where condiments wrap a Beverage object to add behavior at runtime.

Inheritance: beverages extend Beverage
Composition: decorators wrap beverages
Dependency: BeverageMachine uses Beverage
Summary

The refactored design is simpler, more flexible, and easier to extend.