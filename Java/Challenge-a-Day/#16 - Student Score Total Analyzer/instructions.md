# Day 16: Student Score Total Analyzer

**Date:** December 17, 2026  
**Difficulty:** Beginner to Intermediate

## Objective

Practice processing each row of a jagged 2D array and calculating the total of each student's scores.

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
2. Use an outer enhanced for-loop to access each student's row.
3. Use an inner enhanced for-loop to access each score in that row.
4. Calculate the total score for each student separately.
5. Display each student's total on its own line.
6. Your program must support rows with different lengths.

## Expected Output

```text
Student 1 Total: 267
Student 2 Total: 166
Student 3 Total: 362
```

## Topics

- 2D arrays
- Jagged arrays
- Nested enhanced for-loops
- Accumulators
- Processing each row independently

## Restrictions

- Use enhanced for-loops.
- Do not use regular `for` loops.
- Do not use streams or advanced Java features.
- Calculate each student's total separately.

## Algorithm / Approach Explanation

Before coding, explain in your own words:

1. What does the outer loop represent?
2. What does the inner loop represent?
3. Where should you initialize the student's total?
4. When should you display the total?
