# Challenge #6: Subject Enrollment Analyzer

**Date:** December 7, 2026  
**Difficulty:** Medium

## Class Declaration

```java
public class SubjectEnrollmentAnalyzer
```

## Rules

- Use the provided array of subject names.
- Count how many students are enrolled in each subject.
- Display the total number of enrollments and the number of unique subjects.
- Display each subject and its enrollment count.
- Identify and display the subject with the highest enrollment.
- If multiple subjects share the highest enrollment, display all tied subjects.
- Use a HashMap to store the enrollment counts.
- Do not assume the subjects appear in alphabetical order.

## Test Case

Input:

```java
String[] subjects = {"Java", "Math", "Java", "English", "Math", "Java", "Science", "English", "Math"};
```

Expected results:

```text
Total enrollments: 9
Unique subjects: 4

Java: 3
Math: 3
English: 2
Science: 1

Highest enrollment: 3
Most enrolled subjects: Java, Math
```

The order of subjects in the output may vary because of HashMap iteration order.

## Allowed Topics

- Variables and data types
- Arithmetic and assignment operators
- if/else statements
- for and while loops
- Arrays
- HashMap
- put(), get(), getOrDefault(), size(), entrySet()
- Map.Entry
