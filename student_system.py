class Address:
    def __init__(self, street: str, city: str, zip_code: str):
        self.street = street
        self.city = city
        self.zip_code = zip_code

    def display(self) -> None:
        print("Street:", self.street)
        print("City:", self.city)
        print("Zip Code:", self.zip_code)


class Student:
    def __init__(self, name: str, age: int, address: Address):
        self.name = name
        self._age = None
        self.age = age
        self.address = address
        self.courses = []

    @property
    def age(self) -> int:
        return self._age

    @age.setter
    def age(self, value: int) -> None:
        if not isinstance(value, int):
            raise ValueError("Age must be an integer.")

        if value <= 0:
            raise ValueError("Age must be greater than zero.")

        if value < 16 or value > 100:
            raise ValueError("Age must be between 16 and 100.")

        self._age = value

    def add_course(self, course: str) -> None:
        if not course or course.strip() == "":
            raise ValueError("Course name cannot be empty.")

        self.courses.append(course)

    def display(self) -> None:
        print("Student Name:", self.name)
        print("Age:", self.age)
        print("Address:")
        self.address.display()
        print("Courses:", self.courses)


class ScholarshipStudent(Student):
    def __init__(self, name: str, age: int, address: Address, scholarship_amount: float):
        super().__init__(name, age, address)

        if scholarship_amount < 0:
            raise ValueError("Scholarship amount cannot be negative.")

        self.scholarship_amount = scholarship_amount

    def display(self) -> None:
        super().display()
        print("Scholarship Amount:", self.scholarship_amount)


def main() -> None:
    try:
        address1 = Address("Napaam Road", "Tezpur", "784028")

        student1 = Student("Rahul", 20, address1)
        student1.add_course("Java")
        student1.add_course("Python")

        print("Normal Student Details:")
        print("-----------------------")
        student1.display()

        print("\nAfter adding another course:")
        student1.add_course("DBMS")
        student1.display()

        print("\nScholarship Student Details:")
        print("----------------------------")

        address2 = Address("MG Road", "Guwahati", "781001")

        student2 = ScholarshipStudent("Priya", 21, address2, 15000.0)
        student2.add_course("ReactJS")
        student2.add_course("Data Structures")
        student2.display()

    except ValueError as e:
        print("Error:", e)


if __name__ == "__main__":
    main()
