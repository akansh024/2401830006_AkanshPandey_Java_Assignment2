import java.util.*;

// Interface for record operations
interface RecordActions {
    void addStudent(Student student);
    boolean deleteStudent(String rollNo);
    boolean updateStudent(String rollNo, Student updatedStudent);
    Student viewStudent(String rollNo);
    List<Student> viewAllStudents();
    List<Student> searchStudents(String keyword);
}

// Abstract class Person
abstract class Person {
    protected String name;
    protected String email;

    // Constructor overloading
    public Person() {}

    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Abstract method
    public abstract void displayInfo();

    // Concrete methods
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Method to be overridden
    public String getContactInfo() {
        return "Email: " + email;
    }
}

// Student class extending Person
class Student extends Person {
    private String rollNo;
    private String course;
    private double marks;
    private char grade;

    // Constructor overloading
    public Student() {
        super();
    }

    public Student(String name, String email, String rollNo) {
        super(name, email);
        this.rollNo = rollNo;
    }

    public Student(String name, String email, String rollNo, String course) {
        super(name, email);
        this.rollNo = rollNo;
        this.course = course;
    }

    public Student(String name, String email, String rollNo, String course, double marks) {
        super(name, email);
        this.rollNo = rollNo;
        this.course = course;
        this.marks = marks;
        calculateGrade(); // Polymorphism through method call
    }

    // Method overriding - implementing abstract method
    @Override
    public void displayInfo() {
        System.out.println("Student ID: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
    }

    // Method overriding - overriding parent class method
    @Override
    public String getContactInfo() {
        return "Student Email: " + email + " | Roll No: " + rollNo;
    }

    // Method overloading - calculateGrade with different parameters
    public void calculateGrade() {
        if (marks >= 90) grade = 'A';
        else if (marks >= 80) grade = 'B';
        else if (marks >= 70) grade = 'C';
        else if (marks >= 60) grade = 'D';
        else grade = 'F';
    }

    public void calculateGrade(double customMarks) {
        if (customMarks >= 90) grade = 'A';
        else if (customMarks >= 80) grade = 'B';
        else if (customMarks >= 70) grade = 'C';
        else if (customMarks >= 60) grade = 'D';
        else grade = 'F';
    }

    // Getters and setters
    public String getRollNo() { return rollNo; }
    public void setRollNo(String rollNo) { this.rollNo = rollNo; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public double getMarks() { return marks; }
    public void setMarks(double marks) {
        this.marks = marks;
        calculateGrade(); // Automatic grade calculation
    }

    public char getGrade() { return grade; }
    public void setGrade(char grade) { this.grade = grade; }

    @Override
    public String toString() {
        return String.format("Roll No: %s | Name: %s | Course: %s | Marks: %.2f | Grade: %c",
                rollNo, name, course, marks, grade);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student student = (Student) obj;
        return rollNo.equals(student.rollNo);
    }

    @Override
    public int hashCode() {
        return rollNo.hashCode();
    }
}

// StudentManager class implementing RecordActions interface
class StudentManager implements RecordActions {
    private Map<String, Student> students;

    public StudentManager() {
        this.students = new HashMap<>();
    }

    // Implementing interface methods

    @Override
    public void addStudent(Student student) {
        if (students.containsKey(student.getRollNo())) {
            System.out.println("Error: Student with roll number " + student.getRollNo() + " already exists!");
            return;
        }
        students.put(student.getRollNo(), student);
        System.out.println("Student added successfully: " + student.getName());
    }

    @Override
    public boolean deleteStudent(String rollNo) {
        if (students.containsKey(rollNo)) {
            Student removed = students.remove(rollNo);
            System.out.println("Student deleted: " + removed.getName());
            return true;
        }
        System.out.println("Error: Student with roll number " + rollNo + " not found!");
        return false;
    }

    @Override
    public boolean updateStudent(String rollNo, Student updatedStudent) {
        if (!students.containsKey(rollNo)) {
            System.out.println("Error: Student with roll number " + rollNo + " not found!");
            return false;
        }

        // Prevent updating to duplicate roll number (unless it's the same student)
        if (!rollNo.equals(updatedStudent.getRollNo()) &&
                students.containsKey(updatedStudent.getRollNo())) {
            System.out.println("Error: Another student with roll number " +
                    updatedStudent.getRollNo() + " already exists!");
            return false;
        }

        // Remove old entry if roll number changed
        if (!rollNo.equals(updatedStudent.getRollNo())) {
            students.remove(rollNo);
        }

        students.put(updatedStudent.getRollNo(), updatedStudent);
        System.out.println("Student updated successfully: " + updatedStudent.getName());
        return true;
    }

    @Override
    public Student viewStudent(String rollNo) {
        Student student = students.get(rollNo);
        if (student == null) {
            System.out.println("Student with roll number " + rollNo + " not found!");
        }
        return student;
    }

    @Override
    public List<Student> viewAllStudents() {
        return new ArrayList<>(students.values());
    }

    @Override
    public List<Student> searchStudents(String keyword) {
        List<Student> result = new ArrayList<>();
        String lowerKeyword = keyword.toLowerCase();

        for (Student student : students.values()) {
            if (student.getName().toLowerCase().contains(lowerKeyword) ||
                    student.getRollNo().toLowerCase().contains(lowerKeyword) ||
                    student.getCourse().toLowerCase().contains(lowerKeyword) ||
                    student.getEmail().toLowerCase().contains(lowerKeyword)) {
                result.add(student);
            }
        }
        return result;
    }

    // Additional utility methods
    public int getTotalStudents() {
        return students.size();
    }

    public double getClassAverage() {
        if (students.isEmpty()) return 0.0;

        double total = 0;
        for (Student student : students.values()) {
            total += student.getMarks();
        }
        return total / students.size();
    }

    public List<Student> getStudentsByGrade(char grade) {
        List<Student> result = new ArrayList<>();
        for (Student student : students.values()) {
            if (student.getGrade() == grade) {
                result.add(student);
            }
        }
        return result;
    }
}

// Main class to demonstrate the system
public class StudentManagementSystem {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== STUDENT MANAGEMENT SYSTEM ===");
        System.out.println("Demonstrating OOP Concepts: Inheritance, Polymorphism, Interfaces\n");

        // Demonstrate inheritance and polymorphism
        System.out.println("1. DEMONSTRATING INHERITANCE AND POLYMORPHISM:");
        Person person1 = new Student("John Doe", "john@email.com", "S001", "Computer Science", 85.5);
        Person person2 = new Student("Jane Smith", "jane@email.com", "S002", "Mathematics", 92.0);

        // Polymorphic method calls
        System.out.println("\nPolymorphic displayInfo() calls:");
        person1.displayInfo();
        System.out.println();
        person2.displayInfo();

        System.out.println("\nPolymorphic getContactInfo() calls:");
        System.out.println(person1.getContactInfo());
        System.out.println(person2.getContactInfo());

        // Add students to manager
        manager.addStudent((Student) person1);
        manager.addStudent((Student) person2);

        // Demonstrate method overloading
        System.out.println("\n2. DEMONSTRATING METHOD OVERLOADING:");
        Student student3 = new Student();
        student3.setName("Bob Johnson");
        student3.setEmail("bob@email.com");
        student3.setRollNo("S003");
        student3.setCourse("Physics");
        student3.setMarks(78.5); // This uses the first calculateGrade method

        Student student4 = new Student("Alice Brown", "alice@email.com", "S004");
        student4.setCourse("Chemistry");
        student4.calculateGrade(88.0); // This uses the overloaded calculateGrade method

        manager.addStudent(student3);
        manager.addStudent(student4);

        // Demonstrate interface implementation
        System.out.println("\n3. DEMONSTRATING INTERFACE OPERATIONS:");

        // View all students
        System.out.println("\nAll Students:");
        List<Student> allStudents = manager.viewAllStudents();
        for (Student student : allStudents) {
            System.out.println(student);
        }

        // Search students
        System.out.println("\nSearch Results for 'John':");
        List<Student> searchResults = manager.searchStudents("John");
        for (Student student : searchResults) {
            System.out.println(student);
        }

        // Update student
        System.out.println("\nUpdating student S001:");
        Student updatedStudent = new Student("John Doe Updated", "john.updated@email.com",
                "S001", "Computer Science", 90.0);
        manager.updateStudent("S001", updatedStudent);

        // View specific student
        System.out.println("\nViewing student S001:");
        Student viewedStudent = manager.viewStudent("S001");
        if (viewedStudent != null) {
            viewedStudent.displayInfo();
        }

        // Demonstrate duplicate prevention
        System.out.println("\n4. DEMONSTRATING DUPLICATE PREVENTION:");
        Student duplicateStudent = new Student("Duplicate", "duplicate@email.com", "S001", "Biology", 75.0);
        manager.addStudent(duplicateStudent); // This should fail

        // Demonstrate statistics
        System.out.println("\n5. SYSTEM STATISTICS:");
        System.out.println("Total Students: " + manager.getTotalStudents());
        System.out.printf("Class Average: %.2f\n", manager.getClassAverage());

        System.out.println("\nStudents with Grade A:");
        List<Student> gradeAStudents = manager.getStudentsByGrade('A');
        for (Student student : gradeAStudents) {
            System.out.println(student);
        }

        // Demonstrate deletion
        System.out.println("\n6. DEMONSTRATING DELETION:");
        manager.deleteStudent("S003");

        System.out.println("\nFinal Student List:");
        allStudents = manager.viewAllStudents();
        for (Student student : allStudents) {
            System.out.println(student);
        }

        scanner.close();
        System.out.println("\n=== PROGRAM ENDED ===");
    }
}