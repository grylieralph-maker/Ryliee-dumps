# Day 15: 2D Array Explorer

**Difficulty:** Beginner

## Objective

Practice traversing a 2D array using nested enhanced for-loops.

## Given Data

Use this jagged 2D array:

```java
int[][] scores = {
    {90, 85, 92},
    {78, 88},
    {95, 91, 89, 87}
};
```

## Requirements

1. Declare the given `scores` array.
2. Use an outer enhanced for-loop to access each row.
3. Use an inner enhanced for-loop to access each score in that row.
4. Print every score on the same line as the other scores in its row.
5. Move to a new line after finishing each row.

## Expected Output

```text
90 85 92
78 88
95 91 89 87
```

## Topics

- 2D arrays
- Jagged arrays
- Nested enhanced for-loops
- `System.out.print()` and `System.out.println()`

## Restrictions

- Do not use regular `for` loops.
- Do not use `Arrays.deepToString()` or other shortcuts.
- Use nested enhanced for-loops to print the values.

## Algorithm / Approach Explanation

Before or after coding, explain in your own words:

1. What does the outer loop represent?
2. What does the inner loop represent?
3. Why do we print a new line after the inner loop finishes?
