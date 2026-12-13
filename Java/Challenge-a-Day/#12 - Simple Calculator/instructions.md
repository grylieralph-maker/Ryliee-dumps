# Challenge #12 - Simple Calculator

**Date:** December 13, 2026  
**Difficulty:** Easy to Medium

## Goal

Create a simple calculator that allows the user to perform arithmetic operations repeatedly until they choose to stop.

## Requirements

1. Ask the user to enter the first number.
2. Ask the user to enter an operator: `+`, `-`, `*`, or `/`.
3. Ask the user to enter the second number.
4. Calculate and display the result.
5. If the operator is not one of the four supported operators, display an invalid-operator message.
6. Prevent division by zero.
7. After each calculation, ask whether the user wants to calculate again. Continue only when they enter `y`.
8. Use a loop so the calculator can perform multiple calculations.

## Example run

```text
Enter first number: 12
Enter operator (+, -, *, /): *
Enter second number: 4
Result: 48.0

Calculate again? (y/n): y
Enter first number: 10
Enter operator (+, -, *, /): /
Enter second number: 0
Cannot divide by zero.

Calculate again? (y/n): n
Calculator closed.
```

## Constraints

- Use `Scanner` for input.
- Use loops and conditional statements.
- Use arithmetic operators.
- You may use `String.equals()` or a `char` to compare the operator.
- Do not use arrays, collections, methods, or OOP concepts beyond the required class and `main`.
- Exception handling (`try-catch`) is not required yet. We will study it separately.

## Algorithm / approach explanation

Before coding, explain your planned steps in your own words. Include:
- How you will get the numbers and operator.
- How you will decide which operation to perform.
- How you will handle an invalid operator and division by zero.
- How your loop will allow another calculation.

## Test cases

Try at least these cases:

| First number | Operator | Second number | Expected result |
|---:|:---:|---:|---|
| 8 | + | 5 | 13 |
| 9 | - | 12 | -3 |
| 6 | * | 7 | 42 |
| 20 | / | 4 | 5 |
| 20 | / | 0 | Division-by-zero message |
| 5 | % | 2 | Invalid-operator message |
