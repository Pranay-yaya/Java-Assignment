// Assignment 2 – Q5 to Q9 combined in a single file

// Q5: Inheritance & Method Overriding 
abstract class Student {

    private int rollNumber;
    private String name;
    private int semester;

    static String universityName = "ABC University";  // from Q3 idea

    final int MAX_SEMESTER = 8;                       // from Q4 idea

    public Student(int rollNumber, String name, int semester) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.semester = semester;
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

    public abstract double calculateGrade();          // Q2

    public void displayDetails() {                    // Q2
        System.out.println("University: " + universityName);
        System.out.println("Roll No: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.println("Semester: " + semester);
    }

    public final void showRules() {                   // Q4
        System.out.println("Rules: Maintain attendance and follow discipline.");
    }

    public static void displayUniversityName() {      // Q3
        System.out.println("University Name: " + universityName);
    }
}

// Q5: EngineeringStudent extends Student and overrides calculateGrade()
class EngineeringStudent extends Student {

    private double internalMarks;
    private double externalMarks;

    public EngineeringStudent(int rollNumber, String name, int semester,
                              double internalMarks, double externalMarks) {
        super(rollNumber, name, semester);
        this.internalMarks = internalMarks;
        this.externalMarks = externalMarks;
    }

    @Override
    public double calculateGrade() {
        return internalMarks * 0.4 + externalMarks * 0.6;
    }
}


// Q5: MedicalStudent extends Student with different grade logic
class MedicalStudent extends Student {

    private double theoryMarks;
    private double practicalMarks;

    public MedicalStudent(int rollNumber, String name, int semester,
                          double theoryMarks, double practicalMarks) {
        super(rollNumber, name, semester);
        this.theoryMarks = theoryMarks;
        this.practicalMarks = practicalMarks;
    }

    @Override
    public double calculateGrade() {
        return theoryMarks * 0.5 + practicalMarks * 0.5;
    }
}

// ---------- Q6: Interfaces for Multiple Inheritance ----------

interface SportsParticipant {
    void playSport();
}

interface CulturalParticipant {
    void performActivity();
}

// ---------- Q7: Multiple Inheritance Using Interfaces ----------

class AllRounderStudent extends Student
        implements SportsParticipant, CulturalParticipant {

    private double academicScore;

    public AllRounderStudent(int rollNumber, String name, int semester,
                             double academicScore) {
        super(rollNumber, name, semester);
        this.academicScore = academicScore;
    }

    @Override
    public double calculateGrade() {
        return academicScore;
    }

    @Override
    public void playSport() {
        System.out.println(getName() + " is playing cricket.");
    }

    @Override
    public void performActivity() {
        System.out.println(getName() + " is performing a cultural act.");
    }
}

// ---------- Q8 & Q9: Polymorphism, Late Binding, Interface Reference ----------

public class Assignment2_Q5toQ9 {
    public static void main(String[] args) {

        // Q8: Polymorphism & Late Binding with Student reference
        Student s1 = new EngineeringStudent(1, "Rahul", 3, 40, 80);
        Student s2 = new MedicalStudent(2, "Priya", 4, 75, 85);
        Student s3 = new AllRounderStudent(3, "Aman", 2, 88);

        System.out.println("Q8: EngineeringStudent grade = " + s1.calculateGrade());
        System.out.println("Q8: MedicalStudent grade = " + s2.calculateGrade());
        System.out.println("Q8: AllRounderStudent grade = " + s3.calculateGrade());

        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();

        Student.displayUniversityName();
        s1.showRules();

        // Q9: Interface reference & runtime polymorphism
        SportsParticipant sp = new AllRounderStudent(4, "Karan", 1, 90);
        sp.playSport(); 
    }
}
