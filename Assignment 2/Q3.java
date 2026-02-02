public abstract class Q3{
    private int rollNumber;
    private String name;
    private int semester;
    static String universityName;
    static {
        universityName = "ABC University";
    }
    public Q3(int rollNumber, String name, int semester) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.semester = semester;
    }
    public abstract double calculateGrade();
    public void displayDetails() {
        System.out.println("University: " + universityName);
        System.out.println("Roll No: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.println("Semester: " + semester);
    }
    public static void displayUniversityName() {
        System.out.println("University Name: " + universityName);
    }
}
