# Challenge #11: Study Session Analyzer

**Date:** December 12, 2026  
**Difficulty:** Easy to Medium

## Goal

Create a program that summarizes a set of study sessions. This challenge focuses on input, loops, conditions, and arithmetic. No collection or data structure is required.

## Requirements

1. Ask the user how many study sessions they want to record.
2. Reject a session count that is zero or negative.
3. For each session, ask how many minutes they studied.
4. Reject negative study durations. Ask for that session's duration again until a valid value is entered.
5. Calculate the total study time.
6. Count how many sessions lasted at least 60 minutes.
7. Calculate and display the average duration per session.
8. Display the total minutes, average minutes, and number of sessions that lasted at least 60 minutes.

## Example

```text
How many sessions will you record? 3

Session 1 minutes: 30
Session 2 minutes: 75
Session 3 minutes: 45

Total study time: 150 minutes
Average session: 50 minutes
Sessions of at least 60 minutes: 1
```

## Rules

- Use whole numbers for the session count and minutes.
- A duration of 0 is valid.
- A negative duration is invalid.
- The average should be calculated using the number of recorded sessions.
- Do not use arrays, ArrayList, HashMap, methods, or file handling.

## Before Coding: Explain Your Approach

Write your own algorithm or explain in your own words:

1. How will you validate the number of sessions?
2. How will your loop process each session?
3. Which variables will keep track of the total and the qualifying session count?
4. How will you calculate the average after the loop?

## Topics Allowed

- Variables and data types
- Scanner
- Arithmetic and assignment operators
- if/else
- while, for, or do-while loops

