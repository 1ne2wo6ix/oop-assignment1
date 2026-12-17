# OOP Assignment 1: Product / Store

Alim Amantay, IT-2611, variant 5

## What it does

This program models products in a small store. Products can be sold, restocked, discounted and discontinued. The store keeps them in an array and can add, find and remove products, calculate the average price and show which products are available. Invalid values are rejected with `IllegalArgumentException`.

## Files

- `Product.java` - a single product with its data, validation and methods
- `Store.java` - a container that manages products in a fixed-size array
- `Main.java` - a demo of all features of both classes, no user input needed
- `ProductTest.java` - 15 checks (normal, boundary, invalid) that print PASS or FAIL

## How to run

You need JDK 8 or newer. Run from the project folder:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out ProductTest
```