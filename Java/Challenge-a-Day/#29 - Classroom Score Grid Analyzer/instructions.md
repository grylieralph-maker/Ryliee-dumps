# Day 29: Classroom Score Grid Analyzer

**Date:** December 30, 2026  
**Difficulty:** Intermediate  
**Topics:** 2D arrays, arrays, nested loops, enhanced for-loops, conditionals, arithmetic

## Mission

A teacher recorded four students' scores across three subjects. Analyze the score grid using a 2D array.

Use this data:

```java
String[] students = {"Ria", "Ken", "Mia", "Leo"};
String[] subjects = {"Java", "Mathematics", "Science"};

int[][] scores = {
    {88, 76, 91},
    {70, 82, 75},
    {95, 93, 89},
    {64, 72, 68}
};
```

Each row represents one student. Each column represents one subject.

## Requirements

1. Display each student's name and total score.
2. Calculate and display each student's average.
3. Calculate the total score for each subject.
4. Count how many students passed each subject.
5. Identify the student with the highest total score.
6. Count how many students passed all three subjects.

## Rules

- Use the provided arrays.
- A passing score is 75 or higher.
- Use nested loops or enhanced for-loops where appropriate.
- Do not use collections, custom methods, custom classes, lambda expressions, streams, or file handling.
- No user input is required.

## Expected results

- Ria: total 255, average 85.00
- Ken: total 227, average 75.67
- Mia: total 277, average 92.33
- Leo: total 204, average 68.00
- Java passing students: 2
- Mathematics passing students: 3
- Science passing students: 3
- Highest total: Mia, 277
- Students who passed all subjects: 2

**Note:** Use floating-point division when calculating averages so decimal portions are preserved.
