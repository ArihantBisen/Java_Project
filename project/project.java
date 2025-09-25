// File: project.java
// A self-contained console-based Campus Course & Records Manager (CCRM)
// Author: Your Name
// Note: This is a simplified single-file version for learning purposes.
// It demonstrates OOP, Enums, Interfaces, Exceptions, File I/O, and CLI menus.

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;

// ------------------ ENUMS ------------------
enum Semester { SPRING, SUMMER, FALL }
enum Grade {
    S(10), A(9), B(8), C(7), D(6), E(5), F(0);
    private int points;
    Grade(int p){ this.points = p; }
    public int getPoints(){ return points; }
}

// ------------------ ABSTRACT BASE CLASS ------------------
abstract class Person {
    protected String id;
    protected String fullName;
    protected String email;

    public Person(String id, String fullName, String email) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
    }

    // Abstract method (must be implemented by subclasses)
    public abstract void printProfile();
}

// ------------------ STUDENT ------------------
class Student extends Person {
    private boolean active = true;
    private List<Course> enrolledCourses = new ArrayList<>();
    private Map<Course, Grade> transcript = new HashMap<>();
    private LocalDate joinedDate = LocalDate.now();

    public Student(String id, String fullName, String email) {
        super(id, fullName, email);
    }

    public void enroll(Course c) throws Exception {
        if (!active) throw new Exception("Student inactive!");
        if (enrolledCourses.contains(c)) throw new Exception("Already enrolled!");
        enrolledCourses.add(c);
    }

    public void recordGrade(Course c, Grade g) {
        transcript.put(c, g);
    }

    public double computeGPA() {
        if (transcript.isEmpty()) return 0.0;
        int totalCredits = 0;
        int totalPoints = 0;
        for (Map.Entry<Course, Grade> e : transcript.entrySet()) {
            totalCredits += e.getKey().getCredits();
            totalPoints += e.getValue().getPoints() * e.getKey().getCredits();
        }
        return totalCredits == 0 ? 0.0 : (double) totalPoints / totalCredits;
    }

    @Override
    public void printProfile() {
        System.out.println("Student: " + fullName + " (" + id + ")");
        System.out.println("Email: " + email + " | Active: " + active);
        System.out.println("Joined: " + joinedDate);
        System.out.println("Courses: " + enrolledCourses.size() + " | GPA: " + computeGPA());
    }
}

// ------------------ INSTRUCTOR ------------------
class Instructor extends Person {
    private String department;

    public Instructor(String id, String fullName, String email, String dept) {
        super(id, fullName, email);
        this.department = dept;
    }

    @Override
    public void printProfile() {
        System.out.println("Instructor: " + fullName + " (" + id + ")");
        System.out.println("Email: " + email + " | Department: " + department);
    }
}

// ------------------ COURSE ------------------
class Course {
    private String code;
    private String title;
    private int credits;
    private Instructor instructor;
    private Semester semester;

    // Builder Pattern for Course
    public static class Builder {
        private String code;
        private String title;
        private int credits;
        private Instructor instructor;
        private Semester semester;

        public Builder code(String code){ this.code = code; return this; }
        public Builder title(String title){ this.title = title; return this; }
        public Builder credits(int credits){ this.credits = credits; return this; }
        public Builder instructor(Instructor instructor){ this.instructor = instructor; return this; }
        public Builder semester(Semester semester){ this.semester = semester; return this; }
        public Course build(){ return new Course(this); }
    }

    private Course(Builder b){
        this.code = b.code;
        this.title = b.title;
        this.credits = b.credits;
        this.instructor = b.instructor;
        this.semester = b.semester;
    }

    public String getCode(){ return code; }
    public int getCredits(){ return credits; }

    @Override
    public String toString(){
        return code + " - " + title + " (" + credits + " credits, " + semester + ")";
    }
}

// ------------------ SINGLETON CONFIG ------------------
class AppConfig {
    private static AppConfig instance;
    private Path dataPath;

    private AppConfig() {
        dataPath = Paths.get("data");
        try {
            if (!Files.exists(dataPath)) Files.createDirectory(dataPath);
        } catch(IOException e) { e.printStackTrace(); }
    }

    public static AppConfig getInstance() {
        if (instance == null) instance = new AppConfig();
        return instance;
    }

    public Path getDataPath(){ return dataPath; }
}

// ------------------ MAIN APP ------------------
public class project {
    private static Scanner sc = new Scanner(System.in);
    private static List<Student> students = new ArrayList<>();
    private static List<Course> courses = new ArrayList<>();

    public static void main(String[] args) {
        AppConfig cfg = AppConfig.getInstance(); // Singleton in action
        System.out.println("Welcome to Campus Course & Records Manager (CCRM)");

        while(true){
            System.out.println("\n--- MENU ---");
            System.out.println("1. Add Student");
            System.out.println("2. List Students");
            System.out.println("3. Add Course");
            System.out.println("4. List Courses");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();
            sc.nextLine(); // consume newline

            switch(ch){
                case 1 -> addStudent();
                case 2 -> listStudents();
                case 3 -> addCourse();
                case 4 -> listCourses();
                case 5 -> { System.out.println("Goodbye!"); return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void addStudent(){
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();
        System.out.print("Enter Full Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        students.add(new Student(id, name, email));
        System.out.println("Student added!");
    }

    private static void listStudents(){
        if(students.isEmpty()){ System.out.println("No students found."); return; }
        students.forEach(Student::printProfile);
    }

    private static void addCourse(){
        System.out.print("Course Code: ");
        String code = sc.nextLine();
        System.out.print("Title: ");
        String title = sc.nextLine();
        System.out.print("Credits: ");
        int credits = sc.nextInt(); sc.nextLine();
        System.out.print("Semester (SPRING/SUMMER/FALL): ");
        Semester sem = Semester.valueOf(sc.nextLine().toUpperCase());

        Course c = new Course.Builder()
                .code(code).title(title).credits(credits).semester(sem).build();
        courses.add(c);
        System.out.println("Course added!");
    }

    private static void listCourses(){
        if(courses.isEmpty()){ System.out.println("No courses found."); return; }
        courses.forEach(System.out::println);
    }
}





