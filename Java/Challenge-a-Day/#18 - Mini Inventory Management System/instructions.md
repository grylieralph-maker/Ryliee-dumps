# Day 18: Mini Inventory Management System

**Date:** December 19, 2026  
**Difficulty:** Intermediate

## Objective

Build a console-based inventory management system using a HashMap. Each product name will be a key, and its available quantity will be the value.

## Starting Inventory

Use these initial products:

| Product | Quantity |
|---|---:|
| Rice | 25 |
| Milk | 12 |
| Bread | 8 |
| Coffee | 15 |

## Required Features

Create a repeating menu with these options:

1. Add a product
2. Update a product quantity
3. Search for a product
4. Remove a product
5. Display all products
6. Display the number of product types
7. Exit

## Requirements

- Use `HashMap<String, Integer>` to store products and quantities.
- Use `Scanner` to receive user input.
- Use a `while` loop and `switch` statement for the menu.
- Use `entrySet()` to display each product with its quantity.
- Reject negative quantities.
- Handle attempts to add a product that already exists.
- Handle searches, updates, or removals for products that do not exist.
- Keep the program logic inside `main()`. Do not create additional methods yet.

## Topics

- HashMap
- Keys and values
- `put()`, `get()`, `containsKey()`, `remove()`, and `size()`
- `entrySet()`
- While loops
- Switch statements
- Conditionals
- Scanner and input validation

## Restrictions

- Do not use arrays, ArrayLists, nested collections, or OOP concepts beyond the required class and main method.
- Do not use file handling.
- Do not create additional methods.
- Build the features using only topics already covered in the Java roadmap.

## Algorithm / Approach Explanation

Before coding, explain in your own words:

1. How will you create and initialize the inventory?
2. How will the menu keep appearing until the user chooses to exit?
3. How will you add a product while preventing duplicate product names?
4. How will you update a quantity only when the product exists?
5. How will you search for and remove a product?
6. How will you display every product and its quantity?
7. How will you reject negative quantities?
