import java.util.*;
import java.util.stream.Collectors;

class Student {
    private int id;
    private String name;
    private List<String> courses;
    private Map<String, Integer> scores;

    public Student(int id, String name, List<String> courses, Map<String, Integer> scores) {
        this.id = id;
        this.name = name;
        this.courses = courses;
        this.scores = scores;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<String> getCourses() {
        return courses;
    }

    public Map<String, Integer> getScores() {
        return scores;
    }

    public double getAverageScore() {
        return courses.stream()
                .mapToInt(course -> scores.getOrDefault(course, 0))
                .average()
                .orElse(0.0);
    }

    @Override
    public String toString() {
        return "ID: " + id +
                ", Name: " + name +
                ", Average Score: " + String.format("%.2f", getAverageScore());
    }
}

public class StudentPerformanceAnalyzer {

    public static List<Student> getTopNStudents(List<Student> students, int n) {
        return students.stream()
                .sorted(Comparator.comparingDouble(Student::getAverageScore).reversed())
                .limit(n)
                .collect(Collectors.toList());
    }

    public static Map<String, Double> getAverageScorePerCourse(List<Student> students) {
        Set<String> allCourses = getAllUniqueCourses(students);

        Map<String, Double> averageScores = new HashMap<>();

        for (String course : allCourses) {
            double average = students.stream()
                    .filter(student -> student.getCourses().contains(course))
                    .mapToInt(student -> student.getScores().getOrDefault(course, 0))
                    .average()
                    .orElse(0.0);

            averageScores.put(course, average);
        }

        return averageScores;
    }

    public static Set<String> getAllUniqueCourses(List<Student> students) {
        return students.stream()
                .flatMap(student -> student.getCourses().stream())
                .collect(Collectors.toCollection(HashSet::new));
    }

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        Map<String, Integer> scores1 = new HashMap<>();
        scores1.put("Java", 85);
        scores1.put("Python", 90);
        scores1.put("DBMS", 80);

        Map<String, Integer> scores2 = new HashMap<>();
        scores2.put("Java", 78);
        scores2.put("Python", 88);
        scores2.put("OS", 82);

        Map<String, Integer> scores3 = new HashMap<>();
        scores3.put("Java", 92);
        scores3.put("DBMS", 87);
        scores3.put("OS", 91);

        Map<String, Integer> scores4 = new HashMap<>();
        scores4.put("Python", 75);
        scores4.put("DBMS", 70);
        scores4.put("OS", 80);

        students.add(new Student(
                1,
                "Rahul",
                new ArrayList<>(Arrays.asList("Java", "Python", "DBMS")),
                scores1
        ));

        students.add(new Student(
                2,
                "Priya",
                new ArrayList<>(Arrays.asList("Java", "Python", "OS")),
                scores2
        ));

        students.add(new Student(
                3,
                "Amit",
                new ArrayList<>(Arrays.asList("Java", "DBMS", "OS")),
                scores3
        ));

        students.add(new Student(
                4,
                "Neha",
                new ArrayList<>(Arrays.asList("Python", "DBMS", "OS")),
                scores4
        ));

        System.out.println("All Students:");
        students.forEach(System.out::println);

        System.out.println("\nTop 2 Students:");
        List<Student> topStudents = getTopNStudents(students, 2);
        topStudents.forEach(System.out::println);

        System.out.println("\nAverage Score Per Course:");
        Map<String, Double> courseAverages = getAverageScorePerCourse(students);
        courseAverages.forEach((course, average) ->
                System.out.println(course + " : " + String.format("%.2f", average))
        );

        System.out.println("\nAll Unique Courses:");
        Set<String> uniqueCourses = getAllUniqueCourses(students);
        uniqueCourses.forEach(System.out::println);

        System.out.println("\nComplexity Analysis:");
        System.out.println("1. Time complexity of computing course averages: O(C * S * K)");
        System.out.println("   C = number of unique courses, S = number of students, K = courses per student");
        System.out.println("2. Complexity of sorting top N students: O(S log S)");
    }
}
