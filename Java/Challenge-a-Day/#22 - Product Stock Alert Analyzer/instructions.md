# Day 22: Product Stock Alert Analyzer

**Date:** December 23, 2026  
**Difficulty:** Intermediate  
**Topics:** HashMap, loops, conditionals, counters, and output

## Mission

A small store wants to review its product stock. Use a HashMap to identify which products need restocking.

Start with this inventory:

```java
HashMap<String, Integer> inventory = new HashMap<>();

inventory.put("Notebook", 12);
inventory.put("Pen", 4);
inventory.put("Pencil", 0);
inventory.put("Folder", 7);
inventory.put("Eraser", 2);
```

A product is considered low in stock when its quantity is **5 or less**.

## Requirements

1. Display every product and its quantity.
2. Display the products that are low in stock (quantity 5 or less).
3. Count how many products are low in stock.
4. Calculate the total quantity of all products combined.
5. If a product has quantity 0, display a separate out-of-stock message for it.

## Rules

- Use the provided HashMap data.
- Use a loop to traverse the entries.
- Use conditionals and ordinary variables for counting and totaling.
- You may use `entrySet()` and `Map.Entry<String, Integer>`.
- Do not use ArrayList, methods, custom classes, lambda expressions, or file handling.
- No user input is required.

## Expected results

- Low-stock products: Pen, Pencil, Eraser
- Number of low-stock products: 3
- Total quantity: 25
- Out-of-stock product: Pencil

## Your approach

Before coding, explain how you will visit each HashMap entry, check its quantity, and update the counters and total.
