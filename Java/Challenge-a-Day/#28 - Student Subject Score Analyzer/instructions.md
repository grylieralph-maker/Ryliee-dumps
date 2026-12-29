# Day 28: Student Subject Score Analyzer

**Date:** December 29, 2026  
**Difficulty:** Intermediate  
**Topics:** HashMap, ArrayList, loops, conditionals, arithmetic

## Mission

A teacher recorded four students' scores across three subjects. Each student's name is mapped to an ArrayList containing their scores.

Use this data:

```java
HashMap<String, ArrayList<Integer>> scores = new HashMap<>();

scores.put("Ria", new ArrayList<>(Arrays.asList(88, 76, 91)));
scores.put("Ken", new ArrayList<>(Arrays.asList(70, 82, 75)));
scores.put("Mia", new ArrayList<>(Arrays.asList(95, 93, 89)));
scores.put("Leo", new ArrayList<>(Arrays.asList(64, 72, 68)));
```

The scores are ordered as Java, Mathematics, and Science.

## Requirements

1. Display each student's name, total score, and average score.
2. Count how many subjects each student passed.
3. Count the total number of passing scores across the class.
4. Identify the student with the highest individual score and display that score.
5. Calculate the overall class average across all recorded scores.

## Rules

- Use the provided HashMap and ArrayLists.
- A passing score is 75 or higher.
- Use loops, conditionals, and arithmetic.
- You may use `entrySet()` to traverse the HashMap.
- Do not use custom methods, custom classes, lambda expressions, streams, or file handling.
- No user input is required.

## Expected results

- Ria: total 255, average 85.00, passed 3 subjects
- Ken: total 227, average 75.67, passed 2 subjects
- Mia: total 277, average 92.33, passed 3 subjects
- Leo: total 204, average 68.00, passed 0 subjects
- Total passing scores: 8
- Highest individual score: Mia, 95
- Overall class average: 80.25

**Note:** Use a floating-point value when calculating averages so decimal portions are preserved.
