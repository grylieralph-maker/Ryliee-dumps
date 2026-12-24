# Day 23: Shopping Cart Cost Analyzer

**Date:** December 24, 2026  
**Difficulty:** Intermediate  
**Topics:** ArrayList, HashMap, loops, conditionals, and arithmetic

## Mission

A small store wants to calculate the cost of a customer's shopping cart. Product prices are stored in a HashMap, while the cart is stored in an ArrayList.

Use this data:

```java
HashMap<String, Integer> prices = new HashMap<>();
prices.put("Notebook", 25);
prices.put("Pen", 10);
prices.put("Pencil", 5);
prices.put("Folder", 20);
prices.put("Eraser", 8);

ArrayList<String> cart = new ArrayList<>();
cart.add("Notebook");
cart.add("Pen");
cart.add("Pencil");
cart.add("Notebook");
cart.add("Glue");
cart.add("Eraser");
```

## Requirements

1. Display each item in the cart and its price.
2. Calculate the total cost of items that have a listed price.
3. Count how many cart entries have no matching product in the price list.
4. Display unavailable product names.
5. Display the final subtotal and the number of unavailable entries.

## Rules

- Use the provided ArrayList and HashMap.
- Use loops and conditionals.
- You may use `containsKey()`, `get()`, and enhanced for-loops.
- Do not use custom methods, custom classes, lambda expressions, or file handling.
- No user input is required.

## Expected results

- Subtotal: 83
- Unavailable entries: 1
- Unavailable product: Glue

**Note:** Notebook appears twice in the cart, so its price must be counted twice.
