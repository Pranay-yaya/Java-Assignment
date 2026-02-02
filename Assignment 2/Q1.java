public class Q1{
    private int rollNumber;
    private String name;
    private int semester;

    public Q1(int rollNumber, String name, int semester) {
        this.rollNumber = rollNumber;
        this.name = name;
        setSemester(semester);
    }
    public int getRollNumber() {
        return rollNumber;
    }
    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getSemester() {
        return semester;
    }
    public void setSemester(int semester) {
        if (semester < 0) {
            System.out.println("Semester cannot be negative. Setting to 1.");
            this.semester = 1;
        } else {
            this.semester = semester;
        }
    }
}
