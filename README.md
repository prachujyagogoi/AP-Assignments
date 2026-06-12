# AP-Assignment 
# Assignment 8

## Course Enrollment Dashboard in ReactJS

This assignment implements a course enrollment dashboard using ReactJS.

The dashboard maintains a list of enrolled students and allows the user to add students, remove students, sort students by GPA, display unique courses, and filter students by a specific course.

Each student contains:

- id
- name
- enrolledCourses
- gpa

The enrolledCourses field is stored using a Set<string>.

## File

- CourseEnrollmentDashboard.jsx

## Features Implemented

- Add a new student
- Remove a student by ID
- Display students sorted by GPA in descending order
- Display all unique courses across students
- Filter students enrolled in a specific course

## Concepts Used

- ReactJS
- useState
- Map for ID to student mapping
- Set for storing unique courses
- map()
- filter()
- reduce()
- Spread operator
- State update without direct mutation
- Conversion of Set to array before rendering

## How to Use

Import the component in your React app:

jsx import CourseEnrollmentDashboard from "./CourseEnrollmentDashboard";  function App() {   return (     <div>       <CourseEnrollmentDashboard />     </div>   ); }  export default App; 

## How It Works

The component stores students using a Map, where the key is the student ID and the value is the student object.

When a new student is added, a new Map is created using the spread/update approach instead of directly mutating the existing state.

Students are displayed after sorting them by GPA in descending order.

All unique courses are collected using reduce() and stored in a Set.

Filtering is done by checking whether a student's enrolledCourses set contains the selected course.

## Complexity Analysis

### Time Complexity of Filtering Students by Course

The time complexity of filtering students by course is:

text O(n) 

Where:

- n = number of students

This is because the program checks each student once to determine whether the student is enrolled in the given course.

Since enrolledCourses is stored as a Set, checking whether a course exists using .has() takes O(1) average time.

Therefore, total filtering complexity is:

text O(n) 

## Conclusion

This assignment demonstrates the use of React state management with useState, along with JavaScript collections like Map and Set. It also uses array methods such as map(), filter(), and reduce() to manage and display student enrollment data efficiently.
