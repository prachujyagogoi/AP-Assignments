# Assignment 6

## Student Performance Analyzer in Java

This assignment implements a student performance analyzer using Java collections and streams.

Each student contains:

- id
- name
- courses
- scores

The scores field is stored as a Map<String, Integer>, where the key is the course name and the value is the marks obtained in that course.

## File

- StudentPerformanceAnalyzer.java

## Methods Implemented

java List<Student> getTopNStudents(List<Student> students, int n); Map<String, Double> getAverageScorePerCourse(List<Student> students); Set<String> getAllUniqueCourses(List<Student> students); 

## Concepts Used

- ArrayList
- HashMap
- HashSet
- Java Streams
- Comparator
- Generics
- getOrDefault() for handling missing course scores

## Program Features

- Stores student details using appropriate collections.
- Calculates average marks of each student.
- Sorts students by average score in descending order.
- Displays the top N students.
- Calculates average score for each course.
- Displays all unique courses.

## How to Compile

bash javac StudentPerformanceAnalyzer.java 

## How to Run

bash java StudentPerformanceAnalyzer 

## Complexity Analysis

### 1. Time Complexity of Computing Course Averages

The time complexity is:

text O(C * S * K) 

Where:

- C = number of unique courses
- S = number of students
- K = average number of courses per student

This is because for each unique course, the program checks all students and searches whether the student has that course.

### 2. Complexity of Sorting Top N Students

The sorting complexity is:

text O(S log S) 

Where:

- S = number of students

This is because students are sorted using a Comparator based on their average score.
