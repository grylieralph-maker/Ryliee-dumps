# Challenge #5: Student Grade Report

Date: December 6, 2026
Difficulty: Easy-Medium

## Class Declaration

```java
public class StudentGradeReport
```

## Rules

- Create a `HashMap<String, Integer>` to store each student's name and score.
- Add the students and scores from the test case.
- Display the total number of students.
- Calculate and display the class average.
- Find and display the student with the highest score.
- Count how many students passed and failed. A score of 75 or higher is passing.
- Display every student's name and score using `entrySet()`.
- Your solution must still work if the student order or scores change.

## Test Case

| Student | Score |
|---|---:|
| Alex | 88 |
| Bea | 72 |
| Chris | 95 |
| Dana | 64 |
| Eli | 75 |
| Fran | 90 |

## Expected Results

```text
Total students: 6
Class average: 80.67
Highest scorer: Chris (95)
Passed: 4
Failed: 2
```

Display every student's name and score too. The order may differ because HashMap does not guarantee insertion order.

## Allowed Topics

- Variables and data types
- Arithmetic and assignment operators
- if/else
- for and while loops
- Arrays and ArrayList
- HashMap
- put(), get(), getOrDefault(), containsKey(), size(), entrySet()
- Map.Entry
