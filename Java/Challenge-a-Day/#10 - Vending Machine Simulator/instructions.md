# Challenge #10: Vending Machine Simulator

**Date:** December 11, 2026  
**Difficulty:** Medium

## Class Declaration

```java
public class VendingMachineSimulator
```

## Rules

- Start with a product price of 25.00 and a balance of 100.00.
- Display a menu with these options:
  - View balance
  - Buy a product
  - Exit
- Allow the user to make multiple selections until they choose Exit.
- When buying a product, check whether the balance is enough.
- If the balance is enough, subtract the product price and confirm the purchase.
- If the balance is not enough, display an appropriate message without changing the balance.
- If the user enters an invalid menu choice, display an error message.
- Display the remaining balance after a successful purchase.
- Do not allow the balance to become negative.

## Test Case

Starting values:

```text
Product price: 25.00
Starting balance: 100.00
```

Example interaction:

```text
===== VENDING MACHINE =====
1. View Balance
2. Buy Product
3. Exit
Enter choice: 2

Purchase successful!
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
- Store the product price and current balance.
- Keep the menu running until the user exits.
- Handle each menu choice.
- Prevent a purchase when the balance is insufficient.

## Allowed Topics

- Variables and data types
- Scanner
- Arithmetic and assignment operators
- if/else statements
- for, while, and do-while loops
