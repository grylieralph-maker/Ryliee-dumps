# Day 27: Student Performance Matrix Analyzer

**Date:** December 28, 2026  
**Difficulty:** Intermediate  
**Topics:** 2D arrays, nested loops, conditionals, arithmetic

## Mission

A teacher recorded the scores of four students across three subjects. Analyze the score matrix and produce a summary for each student and each subject.

Use this data:

```java
int[][] scores = {
    {85, 90, 78},
    {72, 88, 91},
    {95, 82, 89},
    {68, 74, 80}
};
```

The columns represent Java, Mathematics, and Science, in that order.

## Requirements

1. Display each student's three scores and their total score.
2. Calculate and display each student's average score.
3. Count how many students passed each subject.
4. Identify the subject with the highest class total.
5. Count how many students passed all three subjects.

## Rules

- Use the provided 2D array.
- A passing score is 75 or higher.
- Use nested loops to process the matrix.
- Use conditionals and arithmetic for the calculations.
- Do not use custom methods, custom classes, lambda expressions, collections, or file handling.
- No user input is required.

## Expected results

- Student totals: 253, 251, 266, 222
- Student averages: 84.33, 83.67, 88.67, 74.00
- Passing students in Java: 2
- Passing students in Mathematics: 3
- Passing students in Science: 4
- Highest class subject total: Science, 338
- Students who passed all three subjects: 2

**Note:** Calculate averages using a floating-point value so the decimal portion is not lost.
