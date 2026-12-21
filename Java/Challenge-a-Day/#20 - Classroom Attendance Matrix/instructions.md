#20 - Classroom Attendance Matrix

**Date:** December 21, 2026

## Objective
Analyze a classroom attendance record stored in a 2D array.

## Data
Use this attendance matrix:

```java
int[][] attendance = {
    {1, 1, 0, 1, 1},
    {1, 0, 1, 1, 1},
    {1, 1, 1, 0, 1},
    {0, 1, 1, 1, 0}
};
```

Each row represents one student. Each column represents one school day.
- `1` means present.
- `0` means absent.

## Requirements
1. Display the attendance matrix in a readable format.
2. Count and display the number of days each student was present.
3. Count and display how many students were present each day.
4. Calculate the total number of present records.
5. Calculate the overall attendance percentage. There are 4 students and 5 days.

## Rules
- Use the provided 2D array.
- Use loops, nested loops, variables, arithmetic, and conditionals as needed.
- Do not use ArrayList, HashMap, OOP beyond the required class, or file handling.
- Do not use advanced Java features that have not been covered.

## Expected checks
- Student 1 was present for 4 days.
- Student 2 was present for 4 days.
- Student 3 was present for 4 days.
- Student 4 was present for 3 days.
- Total present records: 15 out of 20.
- Overall attendance: 75%.

Work through the logic yourself before coding.