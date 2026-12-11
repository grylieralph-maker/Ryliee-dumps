# Challenge #8: ATM Transaction Simulator

**Date:** December 9, 2026  
**Difficulty:** Medium

## Class Declaration

```java
public class ATMTransactionSimulator
```

## Rules

- Start with an account balance of 5000.00.
- Display an ATM menu with these choices:
  1. Check Balance
  2. Deposit
  3. Withdraw
  4. Exit
- Ask the user to enter a menu choice.
- If the user chooses Check Balance, display the current balance.
- If the user chooses Deposit, ask for an amount and accept only amounts greater than zero.
- Add a valid deposit to the current balance.
- If the user chooses Withdraw, ask for an amount and accept only amounts greater than zero and not greater than the current balance.
- Subtract a valid withdrawal from the current balance.
- Display the updated balance after every successful deposit or withdrawal.
- Use a `do-while` loop to keep displaying the menu until the user chooses Exit.
- Display a goodbye message when the program ends.
- Display a clear message when the user enters an invalid menu choice or transaction amount.
- Do not use OOP concepts, arrays, ArrayList, HashMap, or file handling.

## Test Case

Input:

```text
1
2
1000
3
2000
4
```

Expected results:

```text
===== ATM MACHINE =====
1. Check Balance
2. Deposit
3. Withdraw
4. Exit

Enter choice: 1
Current Balance: 5000.00

===== ATM MACHINE =====
1. Check Balance
2. Deposit
3. Withdraw
4. Exit

Enter choice: 2
Enter deposit amount: 1000
Deposit successful!
New Balance: 6000.00

===== ATM MACHINE =====
1. Check Balance
2. Deposit
3. Withdraw
4. Exit

Enter choice: 3
Enter withdrawal amount: 2000
Withdrawal successful!
New Balance: 4000.00

===== ATM MACHINE =====
1. Check Balance
2. Deposit
3. Withdraw
4. Exit

Enter choice: 4
Thank you for using our ATM!
```

## Allowed Topics

- Variables and data types
- Arithmetic and assignment operators
- if/else and else-if statements
- do-while loops
- Scanner
- printf() for formatted output
