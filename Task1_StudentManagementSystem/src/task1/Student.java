package task1;

/**
 * Student model class representing a student record.
 * Attributes: id, name, marks
 **/
public class Student {
    private int id;
    private String name;
    private double marks;

    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public String getGrade() {
        if (marks >= 90)
            return "A+";
        if (marks >= 80)
            return "A";
        if (marks >= 70)
            return "B";
        if (marks >= 60)
            return "C";
        if (marks >= 50)
            return "D";
        return "F";
    }

    @Override
    public String toString() {
        return String.format("| %-8d | %-22s | %-8.2f | %-5s |", id, name, marks, getGrade());
    }
}
