package Model;

public class Student {
    private String name;
    private boolean active;
    private int[] grades;

    public Student(String name, boolean active, int[] grades) {
        this.name = name;
        this.active = active;
        this.grades = grades;
    }
}
