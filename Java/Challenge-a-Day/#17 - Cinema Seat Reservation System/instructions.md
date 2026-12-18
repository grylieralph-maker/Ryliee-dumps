# Day 17: Cinema Seat Reservation System

**Date:** December 18, 2026  
**Difficulty:** Beginner to Intermediate

## Objective

Build a simple cinema seat reservation system using a 2D array. Practice accessing individual elements with row and column indexes, updating values, and validating user input.

## Given Data

Use this seating arrangement:

```java
int[][] seats = {
    {0, 0, 0, 0},
    {0, 0, 0, 0},
    {0, 0, 0, 0}
};
```

- `0` means the seat is available.
- `1` means the seat is reserved.

Rows and columns are represented by zero-based array indexes in Java. When asking the user for a row or column, display seat positions starting from 1 and convert them to indexes before accessing the array.

## Requirements

1. Display the seating arrangement.
2. Ask the user for a row and column to reserve.
3. Reserve the selected seat if it is available.
4. Prevent a user from reserving a seat that is already reserved.
5. Reject row and column values outside the seating arrangement.
6. Allow the user to make multiple reservations until they choose to exit.
7. Display the updated seating arrangement after each reservation attempt.

## Example Interaction

```text
=== CINEMA RESERVATION ===

0 0 0 0
0 0 0 0
0 0 0 0

Enter row: 2
Enter column: 3

Seat reserved successfully!

0 0 0 0
0 0 1 0
0 0 0 0
```

## Topics

- 2D arrays
- Rows and columns
- Array indexes
- Nested loops
- Conditionals
- Scanner
- Input validation
- While loops

## Restrictions

- Use a 2D array to represent the seats.
- Do not use ArrayList or HashMap.
- Do not use OOP concepts beyond the required class and main method.
- Do not use file handling or advanced Java features.

## Algorithm / Approach Explanation

Before coding, explain in your own words:

1. How will you access one specific seat using its row and column?
2. How will you check whether that seat is available or already reserved?
3. How will you update the selected seat after a successful reservation?
4. How will you keep the reservation process running until the user exits?
5. How will you prevent invalid row and column indexes?
