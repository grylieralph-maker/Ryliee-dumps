# Day 19: Weekly Sales Grid Analyzer

**Date:** December 20, 2026  
**Difficulty:** Intermediate

## Objective

Analyze a small store's sales across five days and three shifts per day using a 2D array.

## Starting Data

Use this 2D array:

```java
int[][] sales = {
    {1200, 1500, 900},
    {1000, 1800, 1100},
    {1400, 1300, 1600},
    {900, 1200, 1000},
    {1700, 1600, 1900}
};
```

Each row represents one day. Each column represents a shift:
- Column 0: Morning
- Column 1: Afternoon
- Column 2: Evening

## Required Features

1. Display the sales for every day, showing all three shifts.
2. Calculate and display the total sales for each day.
3. Calculate and display the store's total sales for the five days.
4. Find and display the highest single-shift sale.
5. Identify the day and shift where the highest sale happened.

## Requirements

- Use the provided `int[][]` array.
- Use nested loops to process the rows and columns.
- Use variables to keep track of daily totals and the overall total.
- Use conditionals to find the highest sale.
- Remember that array indexes start at 0.
- Keep the program logic inside `main()`.

## Restrictions

- Do not use ArrayList, HashMap, OOP concepts beyond the required class and main method, or file handling.
- Do not change the provided sales data.
- Do not use methods that have not been covered in the roadmap.

## Algorithm / Approach Explanation

Before coding, explain in your own words:

1. How will the outer loop represent each day?
2. How will the inner loop visit the three shifts?
3. How will you calculate each day's total without mixing it with the next day?
4. How will you calculate the overall total?
5. How will you track the highest sale and remember its day and shift indexes?
6. Why might you need to add 1 when displaying the day and shift numbers to the user?
