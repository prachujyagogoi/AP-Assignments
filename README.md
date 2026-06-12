# Assignment 11

## Library System in Python

This assignment implements a simple library system in Python using object-oriented programming concepts.

The system contains a base abstract class LibraryItem and two subclasses:

- Book
- DVD

The program demonstrates abstraction, method overriding, polymorphism, default arguments, and a class/static counter.

## File

- library_system.py

## Classes Implemented

### 1. LibraryItem

LibraryItem is an abstract base class.

It contains common fields:

- title
- year

It also contains an abstract method:

python displayInfo() 

Since LibraryItem is abstract, objects of this class cannot be created directly.

It provides a common structure for all library items.

### 2. Book

Book is a subclass of LibraryItem.

It contains an additional field:

- author

It overrides the displayInfo() method to display book details.

### 3. DVD

DVD is a subclass of LibraryItem.

It contains additional fields:

- duration
- genre

It overrides the displayInfo() method to display DVD details.

## Concepts Used

- Class and object
- Abstraction
- Abstract base class
- ABC
- @abstractmethod
- Inheritance
- Method overriding
- Polymorphism
- Default arguments
- Static method
- Class/static counter
- List collection

## Features Implemented

- Creates a common abstract base class for library items.
- Stores common fields such as title and year in the base class.
- Creates Book and DVD subclasses.
- Overrides displayInfo() in each subclass.
- Stores different library item objects in a single list.
- Calls displayInfo() using polymorphism.
- Uses default arguments in constructors.
- Maintains a counter for total library items created.

## Abstraction Used

Abstraction is implemented using the ABC module and @abstractmethod.

python from abc import ABC, abstractmethod 

The base class LibraryItem contains the abstract method displayInfo().

python class LibraryItem(ABC):     @abstractmethod     def displayInfo(self) -> None:         pass 

This ensures that every subclass must provide its own implementation of displayInfo().

## Method Overriding

Both Book and DVD override the displayInfo() method.

Example:

python class Book(LibraryItem):     def displayInfo(self) -> None:         print("Item Type: Book")         print("Title:", self.title)         print("Year:", self.year)         print("Author:", self.author) 

The same method name behaves differently depending on the object type.

## Polymorphism

Polymorphism is shown by storing Book and DVD objects in a list of LibraryItem references.

python items: list[LibraryItem] = []  items.append(Book("The Alchemist", 1988, "Paulo Coelho")) items.append(DVD("Inception", 2010, 148, "Science Fiction")) 

When displayInfo() is called, the correct overridden method is executed.

python for item in items:     item.displayInfo() 

This demonstrates runtime polymorphism.

## Default Arguments

Default arguments are used in the constructors.

Example:

python def __init__(self, title: str = "Unknown Title", year: int = 0): 

This allows objects to be created even when some values are not provided.

Example:

python default_book = Book() 

## Static/Class Counter

A class variable item_count is used to count the total number of library items created.

python item_count = 0 

Every time a new library item is created, the counter increases.

python LibraryItem.item_count += 1 

The static method returns the total count.

python @staticmethod def get_item_count() -> int:     return LibraryItem.item_count 

## How to Run

bash python3 library_system.py 

## Sample Output

text Library Items: ======================== Item Type: Book Title: The Alchemist Year: 1988 Author: Paulo Coelho ------------------------ Item Type: Book Title: Clean Code Year: 2008 Author: Robert C. Martin ------------------------ Item Type: DVD Title: Inception Year: 2010 Duration: 148 minutes Genre: Science Fiction ------------------------ Item Type: DVD Title: Interstellar Year: 2014 Duration: 169 minutes Genre: Science Fiction ------------------------ Item Type: Book Title: Unknown Title Year: 0 Author: Unknown Author ------------------------ Total Library Items: 5 

## Conclusion

This assignment demonstrates the use of abstraction, inheritance, method overriding, and polymorphism in Python. The LibraryItem class provides a common structure, while Book and DVD provide their own specific implementations. The program also shows the use of default arguments and a static/class counter to count the total number of library items.
