# Challenge #9: Shopping Cart Checkout

**Date:** December 10, 2026  
**Difficulty:** Medium

## Class Declaration

```java
public class ShoppingCartCheckout
```

## Rules

- Use the provided arrays of product names, prices, and quantities.
- Each index represents one product. For example, the first product name matches the first price and the first quantity.
- Calculate the total cost for each product using its price and quantity.
- Calculate and display the subtotal of all products.
- Apply a 10% discount if the subtotal is at least 1,000. Otherwise, no discount is applied.
- Calculate the final total after the discount.
- Display a receipt showing each product, its quantity, and its total cost.
- Display the subtotal, discount amount, and final total.
- Do not assume the products are arranged in any particular order.

## Test Case

Input:

```java
String[] products = {"Notebook", "Pen", "Bag", "Folder"};
double[] prices = {50.00, 15.00, 650.00, 25.00};
int[] quantities = {4, 5, 1, 2};
```

Expected results:

```text
===== SHOPPING RECEIPT =====
Notebook x 4: 200.00
Pen x 5: 75.00
Bag x 1: 650.00
Folder x 2: 50.00

Subtotal: 975.00
Discount: 0.00
Final Total: 975.00
```

## Allowed Topics

- Variables and data types
- Arithmetic and assignment operators
- if/else statements
- for and while loops
- Arrays
- Array.length
- printf() for formatted output
