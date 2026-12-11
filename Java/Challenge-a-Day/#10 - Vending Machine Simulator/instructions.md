# Challenge #10: Vending Machine Simulator

**Date:** December 11, 2026  
**Difficulty:** Medium

## Class Declaration

```java
public class VendingMachineSimulator
```

## Starting Values

- Starting balance: 100.00

## Product Menu

When the user chooses **Buy Product**, display these products:

| Choice | Product | Price |
|---|---|---:|
| 1 | Chips | 15.00 |
| 2 | Biscuits | 20.00 |
| 3 | Soda | 25.00 |
| 4 | Chocolate | 30.00 |
| 5 | Sandwich | 40.00 |

The product prices are fixed. The user chooses a product, not an amount to spend.

## Rules

- Display a main menu with these options:
  - View balance
  - Buy product
  - Exit
- Allow the user to make multiple main-menu selections until they choose Exit.
- When the user chooses Buy Product, display the product menu.
- Let the user select one of the five products.
- Check whether the current balance is enough to buy the selected product.
- If the balance is enough, subtract the product price, confirm the purchase, and display the remaining balance.
- If the balance is not enough, display an insufficient-balance message and do not change the balance.
- If the user enters an invalid main-menu or product-menu choice, display an error message.
- Do not allow the balance to become negative.
- After a purchase attempt, return to the main menu.

## Test Case

Starting balance:

```text
100.00
```

Example interaction:

```text
===== VENDING MACHINE =====
1. View Balance
2. Buy Product
3. Exit
Enter choice: 2

===== PRODUCTS =====
1. Chips - 15.00
2. Biscuits - 20.00
3. Soda - 25.00
4. Chocolate - 30.00
5. Sandwich - 40.00
Choose a product: 3

Purchase successful! You bought Soda.
Remaining balance: 75.00

===== VENDING MACHINE =====
1. View Balance
2. Buy Product
3. Exit
Enter choice: 1

Current balance: 75.00

===== VENDING MACHINE =====
1. View Balance
2. Buy Product
3. Exit
Enter choice: 3

Thank you!
```

Your output may differ in wording, but the calculations and behavior must be correct.

## Explain Your Approach

Before coding, explain how you plan to:
- Store the current balance and the fixed prices of the products.
- Keep the main menu running until the user exits.
- Display and handle the product menu.
- Check whether the balance is enough before completing a purchase.
- Return to the main menu after a purchase attempt.

## Allowed Topics

- Variables and data types
- Scanner
- Arithmetic and assignment operators
- if/else statements
- switch statements
- for, while, and do-while loops
