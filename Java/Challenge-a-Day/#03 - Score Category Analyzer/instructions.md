# Challenge #3: Score Category Analyzer

**Date:** December 4, 2026  
**Difficulty:** Easy-Medium

## Class Declaration

```java
public class ScoreCategoryAnalyzer
```

## Rules

- Use the provided array of student scores.
- Validate each score before categorizing it:
  - Scores below 0 or above 100 are **Invalid**.
  - Scores from 0 to 100 must be categorized:
    - **Excellent:** 90 to 100
    - **Passed:** 75 to 89
    - **Needs Improvement:** 50 to 74
    - **Failed:** 0 to 49
- Do not stop the program when an invalid score is found. Continue checking the remaining scores.
- Count how many students belong to each valid category, and count invalid scores separately.
- Display the total number of scores, the number of valid students, and the count for each category, including Invalid.
- Invalid scores must not be included in the valid student count.
- Use a HashMap to store the category counts.
- Your program must still work if the array contains scores in a different order.

## Test Case

Input:

```java
int[] scores = {85, 42, 76, 90, 58, 100, 67, 39, 76, 88, 101, -5};
```

Expected output:

```text
Total scores: 12
Valid students: 10
Excellent: 2
Passed: 4
Needs Improvement: 2
Failed: 2
Invalid: 2
```

## Allowed Topics

- Variables and data types
- Arithmetic and assignment operators
- if/else statements
- for and while loops
- Arrays
- HashMap
- put(), get(), getOrDefault(), size(), entrySet()
- Map.Entry
