# Day 14: Student Grade Statistics

**Difficulty:** Intermediate

## Objective

Create a Java program that records students' grades and calculates basic statistics.

## Requirements

1. Ask how many students' grades will be recorded.
2. Reject student counts less than or equal to zero.
3. Ask for each student's grade.
4. Accept grades from 0 to 100 only.
5. Handle nonnumeric input using `try-catch` and `InputMismatchException`.
6. Invalid input must not cause the program to skip a student.
7. Calculate and display:
   - Total grades
   - Average grade
   - Highest grade
   - Lowest grade
   - Number of passing students (75 or higher)

## Sample Run

```text
Number of students: 3

Student 1 grade: 85
Student 2 grade: 70
Student 3 grade: 95

Total grades: 250
Average grade: 83.33
Highest grade: 95
Lowest grade: 70
Passed: 2
```

## Topics

- Scanner
- Loops
- Conditionals
- try-catch
- InputMismatchException

## Restrictions

- Do not use arrays or collections.
- Use only concepts covered so far.
- Invalid input must retry the current student's grade.

## Algorithm / Approach Explanation

Before or after coding, explain in your own words:

1. How will you keep track of the highest and lowest grades?
2. How will you make sure invalid input retries the current student's grade?
3. How will you calculate the average?
