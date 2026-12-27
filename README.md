# Campus Cafe Inventory Management System

## Project Description

The Campus Cafe Inventory Management System is a Java program that manages product inventory using classes, objects, constructors, arrays, loops, and user input. It allows users to add products, display inventory, calculate stock value, find average prices, restock products, and duplicate existing products.

## Assignment Questions

### 1. What did you predict for Warmup.java, and what did it actually print?

I predicted that integer casting would produce `7`,
the double variable would print `5.0`, 
and converting `130` to a byte would print -126.
The actual result was `7`, `5.0`, and `-126`.
(the byte data type has a range of -128 to 127, so the value overflowed) 

The switch statement printed both `Two` and `Three` because the absence of a `break` statement caused fall-through.

### 2. What is the difference between static and instance variables?

A static variable belongs to the class and is shared by all objects created from that class. 

An instance variable belongs to an individual object, meaning each object has its own separate value. 

In this project, `totalProducts` is static, while `name`, `price`, and `quantity` are instance variables.

### 3. What does a copy constructor do?

A copy constructor creates a new object by copying the values of an existing object. In this project, the Product copy constructor copies the `name`, `price`, and `quantity` from the original product into a new object. Changing the copied object's instance variables does not affect the original object.

### 4. Why is explicit `(int)` casting required?

Java requires explicit casting when converting a `double` into an `int` because the conversion may cause a loss of decimal precision. The `(int)` cast tells Java to remove the fractional part of the number rather than round it. For example, converting `12.75` to an integer produces `12`.

## Technologies Used

- Java
- IntelliJ IDEA
- Java `Scanner` class for user input

## How to Run

1. Open the project in IntelliJ IDEA.
2. Make sure `Product.java`, `Main.java`, and `Warmup.java` are in the project. 
3. Run Warmup.java to see the casting and switch statement examples. 
4. Run Main.java to start the inventory management system.