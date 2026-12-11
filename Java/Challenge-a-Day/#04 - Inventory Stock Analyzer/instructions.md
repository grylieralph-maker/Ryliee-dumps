# Challenge #4: Inventory Stock Analyzer

Date: December 5, 2026
Difficulty: Easy-Medium

## Class Declaration

```java
public class InventoryStockAnalyzer
```

## Rules

- Create a `HashMap<String, Integer>` to store product names and their stock quantities.
- Add the products and quantities from the test case.
- Display the total number of product types.
- Calculate and display the total number of units in stock.
- Find and display the product with the highest stock quantity.
- Count and display how many products are out of stock.
- Display every product and its quantity using `entrySet()`.
- Your solution must work correctly if the quantities or product order change.

## Test Case

Use these product quantities:

| Product | Quantity |
|---|---:|
| rice | 25 |
| eggs | 0 |
| milk | 12 |
| bread | 8 |
| coffee | 12 |
| sugar | 30 |

## Expected Results

```text
Total product types: 6
Total units in stock: 87
Highest stock: sugar (30)
Out of stock products: 1

Product stock:
rice: 25
eggs: 0
milk: 12
bread: 8
coffee: 12
sugar: 30
```

The order of the product stock lines may differ because HashMap does not guarantee insertion order.

## Allowed Topics

- Variables and data types
- Arithmetic and assignment operators
- if/else
- for and while loops
- Arrays
- ArrayList
- HashMap
- put(), get(), getOrDefault(), containsKey(), size(), entrySet()
- Map.Entry
