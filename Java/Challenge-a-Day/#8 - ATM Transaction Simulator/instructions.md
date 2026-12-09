# Challenge #8: ATM Transaction Simulator

**Date:** December 9, 2026  
**Difficulty:** Medium

## Class Declaration

```java
public class ATMTransactionSimulator
```

## Scenario

Create a simple ATM program that lets a user check their balance, deposit money, withdraw money, or exit.

## Starting Balance

```text
5000.00
```

## Requirements

1. Display an ATM menu with these choices:
   - Check Balance
   - Deposit
   - Withdraw
   - Exit
2. Ask the user to enter a menu choice.
3. Check Balance: display the current balance.
4. Deposit: ask for an amount. Accept only amounts greater than zero. Add a valid deposit to the balance.
5. Withdraw: ask for an amount. Accept only amounts greater than zero and not greater than the current balance. Subtract a valid withdrawal from the balance.
6. Display the updated balance after every successful deposit or withdrawal.
7. Keep showing the menu until the user chooses Exit.
8. Display a goodbye message when the program ends.
9. Handle an invalid menu choice with a clear message.

## Example Interaction

```text
===== ATM MACHINE =====
1. Check Balance
2. Deposit
3. Withdraw
4. Exit

Enter choice: 1
Current Balance: 5000.00

Enter choice: 2
Enter deposit amount: 1000
Deposit successful!
New Balance: 6000.00

Enter choice: 3
Enter withdrawal amount: 2000
Withdrawal successful!
New Balance: 4000.00

Enter choice: 4
Thank you for using our ATM!
```

## Rules

- Use the starting balance of 5000.00.
- Use Scanner for user input.
- Use a loop to keep the menu running.
- Use conditional statements to process the user's choice and validate transaction amounts.
- Do not use OOP concepts, arrays, ArrayList, HashMap, or file handling.
- Do not copy the example interaction as fixed output. The program must respond to the user's actual input.

## Class File

Save your code as `ATMTransactionSimulator.java`.
