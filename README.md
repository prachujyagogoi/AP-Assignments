# Assignment 10

## Student System in Python

This assignment implements a student system in Python using object-oriented programming concepts.

The system contains three classes:

- Address
- Student
- ScholarshipStudent

The program demonstrates composition, property-based validation, inheritance, method overriding, use of super(), and mutable list behavior.

## File

- student_system.py

## Classes Implemented

### 1. Address

The Address class stores the address details of a student.

It contains the following fields:

- street
- city
- zipCode

### 2. Student

The Student class stores student details.

It contains the following fields:

- name
- _age
- address
- courses

The age is stored as a protected attribute _age.

The value of age is controlled using @property and setter method.

The class contains the following methods:

- add_course()
- display()

### 3. ScholarshipStudent

The ScholarshipStudent class extends the Student class.

It contains an additional field:

- scholarshipAmount

It overrides the display() method and uses super() to call the parent class display method.

## Concepts Used

- Class and object
- Composition
- Protected attribute
- @property
- Setter method
- Data validation
- Inheritance
- Method overriding
- super()
- Mutable list behavior
- Exception handling

## Features Implemented

- Stores student name, age, address, and course list.
- Uses an Address object inside the Student class.
- Validates age using @property.
- Adds courses using add_course().
- Displays student details using display().
- Extends Student using ScholarshipStudent.
- Displays scholarship amount for scholarship students.
- Shows that course list updates persist because lists are mutable.

## Composition Used

Composition is shown because a Student has an Address.

python address1 = Address("Napaam Road", "Tezpur", "784028") student1 = Student("Rahul", 20, address1) 

Here, the Student object contains an Address object.

This represents a HAS-A relationship.

text Student HAS-A Address 

## Age Validation Using @property

The age is stored as a protected attribute:

python self._age = None 

The age is accessed and updated using @property.

python @property def age(self) -> int:     return self._age 

The setter validates age before assigning it.

python @age.setter def age(self, value: int) -> None:     if not isinstance(value, int):         raise ValueError("Age must be an integer.")      if value <= 0:         raise ValueError("Age must be greater than zero.")      if value < 16 or value > 100:         raise ValueError("Age must be between 16 and 100.")      self._age = value 

## Inheritance and Method Overriding

ScholarshipStudent extends the Student class.

python class ScholarshipStudent(Student): 

It overrides the display() method.

python def display(self) -> None:     super().display()     print("Scholarship Amount:", self.scholarship_amount) 

Here, super().display() calls the parent class display method.

## Mutable List Behavior

The course list is mutable.

When a new course is added using add_course(), the same course list is updated.

python student1.add_course("Java") student1.add_course("Python") student1.add_course("DBMS") 

The updates persist because lists in Python are mutable.

## How to Run

bash python3 student_system.py 

## Sample Output

text Normal Student Details: ----------------------- Student Name: Rahul Age: 20 Address: Street: Napaam Road City: Tezpur Zip Code: 784028 Courses: ['Java', 'Python']  After adding another course: Student Name: Rahul Age: 20 Address: Street: Napaam Road City: Tezpur Zip Code: 784028 Courses: ['Java', 'Python', 'DBMS']  Scholarship Student Details: ---------------------------- Student Name: Priya Age: 21 Address: Street: MG Road City: Guwahati Zip Code: 781001 Courses: ['ReactJS', 'Data Structures'] Scholarship Amount: 15000.0 

## Conclusion

This assignment demonstrates important object-oriented programming concepts in Python. It shows composition through the relationship between Student and Address, validation using @property, inheritance through ScholarshipStudent, method overriding using super(), and mutable list behavior through course list updates.
