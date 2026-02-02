public abstract class Q2 {

    private int rollNumber;
    private String name;
    private int semester;

    public Q2(int rollNumber, String name, int semester) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.semester = semester;
    }
    public abstract double calculateGrade();
    public void displayDetails() {
        System.out.println("Roll No: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.println("Semester: " + semester);
    }
    public int getRollNumber() {
        return rollNumber;
    }
    public String getName() {
        return name;
    }
    public int getSemester() {
        return semester;
    }
}

