# Day 24: Inventory Value Analyzer

**Date:** December 25, 2026  
**Difficulty:** Intermediate  
**Topics:** HashMap, loops, conditionals, arithmetic, and entrySet()

## Mission

A small shop wants to know the total value of its current inventory. Product quantities and product prices are stored in separate HashMaps.

Use this data:

```java
HashMap<String, Integer> quantities = new HashMap<>();
quantities.put("Notebook", 12);
quantities.put("Pen", 4);
quantities.put("Pencil", 0);
quantities.put("Folder", 7);
quantities.put("Eraser", 2);

HashMap<String, Integer> prices = new HashMap<>();
prices.put("Notebook", 25);
prices.put("Pen", 10);
prices.put("Pencil", 5);
prices.put("Folder", 20);
prices.put("Eraser", 8);
```

## Requirements

1. Display each product, its quantity, its unit price, and its total value.
2. Calculate each product's value by multiplying its quantity by its unit price.
3. Calculate the total value of all inventory.
4. Count how many products are out of stock.
5. Identify the product with the highest total inventory value.

## Rules

- Use the provided HashMaps.
- Use loops, conditionals, and arithmetic.
- Traverse the quantities map using `entrySet()`.
- Use the product name from each entry to look up its price in the prices map.
- You may use `get()` and `containsKey()`.
- Do not use custom methods, custom classes, lambda expressions, or file handling.
- No user input is required.

## Expected results

- Total inventory value: 478
- Out-of-stock products: 1
- Highest inventory value: Notebook, worth 300

**Note:** A product with zero quantity contributes zero to the inventory value, but it must still be counted as an out-of-stock product.
