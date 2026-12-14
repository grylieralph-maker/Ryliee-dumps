# Challenge #13: Safe Score Analyzer

**Date:** December 14, 2026  
**Difficulty:** Beginner to Intermediate  
**Topics:** Scanner, loops, input validation, try-catch, InputMismatchException

## Objective

Build a program that collects student scores, validates the input, and calculates class statistics.

## Requirements

1. Ask how many students' scores will be recorded.
2. Reject non-numeric input using try-catch and InputMismatchException.
3. Reject a student count less than or equal to zero.
4. Collect each student's score.
5. Accept scores only from 0 to 100.
6. Calculate the total and average score.
7. Count how many students passed. A passing score is 75 or higher.
8. Keep asking after invalid input instead of terminating the program.

## Example

```text
Number of students: 3

Student 1 score: 85
Student 2 score: 70
Student 3 score: 90

Total score: 245
Average score: 81.67
Students passed: 2
```

## Constraints

- Use Scanner for input.
- Use try-catch and InputMismatchException for non-numeric input.
- Use loops for validation.
- Do not use arrays or collections.
- Do not let invalid input terminate the program.

## Algorithm / Approach Explanation

Before coding, explain:
1. How will you handle non-numeric input?
2. How will you retry invalid student counts and scores?
3. How will you calculate the average and passing count?

Write your algorithm first, then implement the solution.
