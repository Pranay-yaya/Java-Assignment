public abstract class Q4{

    private int rollNumber;
    private String name;
    private int semester;
    final int MAX_SEMESTER = 8;
    static String universityName;
    static {
        universityName = "ABC University";
    }
    public Q4(int rollNumber, String name, int semester) {
        this.rollNumber = rollNumber;
        this.name = name;
        setSemester(semester);
    }
    public void setSemester(int semester) {
        if (semester < 0 || semester > MAX_SEMESTER) {
            System.out.println("Invalid semester. Setting to 1.");
            this.semester = 1;
        } else {
            this.semester = semester;
        }
    }
    public abstract double calculateGrade();

    public void displayDetails() {
        System.out.println("University: " + universityName);
        System.out.println("Roll No: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.println("Semester: " + semester);
    }
    public final void showRules() {
        System.out.println("Rules: Maintain attendance and follow discipline.");
    }
}
