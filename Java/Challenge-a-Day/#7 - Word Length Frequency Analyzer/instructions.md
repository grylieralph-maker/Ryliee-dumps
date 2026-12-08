# Challenge #7: Word Length Frequency Analyzer

**Date:** December 8, 2026  
**Difficulty:** Medium

## Class Declaration

```java
public class WordLengthFrequencyAnalyzer
```

## Rules

- Use the provided array of words.
- Count how many words have each word length.
- Store each word length as a key in a HashMap and its frequency as the value.
- Display the total number of words and the number of different word lengths.
- Display each word length and its frequency.
- Identify the word length that occurs most often.
- If multiple word lengths tie for the highest frequency, display all of them.
- Do not assume the words are arranged in any particular order.

## Test Case

Input:

```java
String[] words = {"java", "map", "code", "loop", "array", "if", "class", "int", "data", "list"};
```

Expected results:

```text
Total words: 10
Different word lengths: 4

Length 2: 1
Length 3: 3
Length 4: 4
Length 5: 2

Highest frequency: 4
Most common word length: 4
```

The order of entries may vary because of HashMap iteration order.

## Allowed Topics

- Variables and data types
- Arithmetic and assignment operators
- if/else statements
- for and while loops
- Arrays
- HashMap
- put(), get(), getOrDefault(), size(), entrySet()
- Map.Entry
