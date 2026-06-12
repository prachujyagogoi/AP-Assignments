import React, { useState } from "react";

function CourseEnrollmentDashboard() {
  const [studentsMap, setStudentsMap] = useState(
    new Map([
      [
        1,
        {
          id: 1,
          name: "Rahul",
          enrolledCourses: new Set(["Java", "DBMS"]),
          gpa: 8.5,
        },
      ],
      [
        2,
        {
          id: 2,
          name: "Priya",
          enrolledCourses: new Set(["React", "Java"]),
          gpa: 9.1,
        },
      ],
      [
        3,
        {
          id: 3,
          name: "Amit",
          enrolledCourses: new Set(["Python", "DBMS"]),
          gpa: 7.8,
        },
      ],
    ])
  );

  const [id, setId] = useState("");
  const [name, setName] = useState("");
  const [courses, setCourses] = useState("");
  const [gpa, setGpa] = useState("");
  const [filterCourse, setFilterCourse] = useState("");

  const addStudent = () => {
    if (!id || !name || !courses || !gpa) {
      alert("Please fill all fields");
      return;
    }

    const courseSet = new Set(
      courses.split(",").map((course) => course.trim())
    );

    const newStudent = {
      id: Number(id),
      name,
      enrolledCourses: courseSet,
      gpa: Number(gpa),
    };

    setStudentsMap((prevMap) => {
      const updatedMap = new Map(prevMap);
      updatedMap.set(newStudent.id, newStudent);
      return updatedMap;
    });

    setId("");
    setName("");
    setCourses("");
    setGpa("");
  };

  const removeStudent = (studentId) => {
    setStudentsMap((prevMap) => {
      const updatedMap = new Map(prevMap);
      updatedMap.delete(studentId);
      return updatedMap;
    });
  };

  const studentsArray = [...studentsMap.values()];

  const sortedStudents = [...studentsArray].sort((a, b) => b.gpa - a.gpa);

  const allUniqueCourses = studentsArray.reduce((courseSet, student) => {
    student.enrolledCourses.forEach((course) => courseSet.add(course));
    return courseSet;
  }, new Set());

  const filteredStudents = filterCourse
    ? sortedStudents.filter((student) =>
        student.enrolledCourses.has(filterCourse)
      )
    : sortedStudents;

  return (
    <div>
      <h2>Course Enrollment Dashboard</h2>

      <h3>Add New Student</h3>

      <input
        type="number"
        placeholder="Enter ID"
        value={id}
        onChange={(e) => setId(e.target.value)}
      />

      <input
        type="text"
        placeholder="Enter Name"
        value={name}
        onChange={(e) => setName(e.target.value)}
      />

      <input
        type="text"
        placeholder="Courses separated by comma"
        value={courses}
        onChange={(e) => setCourses(e.target.value)}
      />

      <input
        type="number"
        step="0.1"
        placeholder="Enter GPA"
        value={gpa}
        onChange={(e) => setGpa(e.target.value)}
      />

      <button onClick={addStudent}>Add Student</button>

      <h3>Filter Students by Course</h3>

      <input
        type="text"
        placeholder="Enter course name"
        value={filterCourse}
        onChange={(e) => setFilterCourse(e.target.value)}
      />

      <h3>All Unique Courses</h3>
      <ul>
        {[...allUniqueCourses].map((course) => (
          <li key={course}>{course}</li>
        ))}
      </ul>

      <h3>Students Sorted by GPA</h3>

      {filteredStudents.map((student) => (
        <div key={student.id}>
          <p>
            <strong>ID:</strong> {student.id}
          </p>
          <p>
            <strong>Name:</strong> {student.name}
          </p>
          <p>
            <strong>GPA:</strong> {student.gpa}
          </p>
          <p>
            <strong>Courses:</strong>{" "}
            {[...student.enrolledCourses].join(", ")}
          </p>

          <button onClick={() => removeStudent(student.id)}>
            Remove Student
          </button>

          <hr />
        </div>
      ))}

      <h3>Complexity Analysis</h3>
      <p>
        Time complexity of filtering students by course is O(n), where n is the
        number of students.
      </p>
    </div>
  );
}

export default CourseEnrollmentDashboard;
