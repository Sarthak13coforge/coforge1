package Assignment;

public class Student {

    String name;
    int marks;

    Student(String name, int marks) throws InvalidMarksException {

        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Marks should be between 0 and 100.");
        }

        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("Name : " + name);
        System.out.println("Marks : " + marks);
    }
}