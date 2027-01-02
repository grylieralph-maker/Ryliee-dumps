# Day 32: Weekly Attendance Pattern Analyzer

**Date:** January 2, 2027  
**Difficulty:** Intermediate  
**Topics:** 1D arrays, 2D arrays, nested loops, conditionals, arithmetic

## Mission

A teacher recorded the attendance of five students across seven days. Analyze the attendance grid and summarize the weekly patterns.

Use this data:

```java
String[] students = {"Ava", "Ben", "Cara", "Drew", "Eli"};
String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};

int[][] attendance = {
    {1, 1, 0, 1, 1, 1, 0},
    {1, 1, 1, 1, 1, 1, 1},
    {0, 1, 1, 0, 1, 0, 1},
    {1, 0, 1, 1, 0, 1, 1},
    {0, 0, 1, 1, 1, 0, 0}
};
```

Each row represents one student. Each column represents one day.

- `1` means present.
- `0` means absent.

## Requirements

1. Display each student's total number of present days.
2. Find each student's longest consecutive attendance streak.
3. Calculate the total number of present students for each day.
4. Identify all days tied for the highest attendance.
5. Count students who had perfect attendance for the week.
6. Calculate the total number of absences across the class.

## Rules

- Use the provided arrays.
- Use loops, nested loops, and conditionals.
- Do not use collections, custom methods, custom classes, lambda expressions, streams, or file handling.
- No user input is required.
- Handle ties when identifying the day or days with the highest attendance.

## Expected results

- Ava: 5 present days, longest streak 3
- Ben: 7 present days, longest streak 7
- Cara: 4 present days, longest streak 2
- Drew: 5 present days, longest streak 2
- Eli: 3 present days, longest streak 3
- Highest daily attendance: 4 students
- Days tied for highest attendance: Wednesday, Thursday, Friday
- Perfect attendance: 1 student
- Total absences: 11

