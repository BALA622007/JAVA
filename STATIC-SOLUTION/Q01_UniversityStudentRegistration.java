class Student {
    private static int totalRegistrations = 0;
    private final int studentId;
    private final String name;

    Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        totalRegistrations++;
    }

    void display() {
        System.out.println("Student ID: " + studentId + " | Name: " + name);
    }

    static int getTotalRegistrations() {
        return totalRegistrations;
    }
}

public class Q01_UniversityStudentRegistration {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Arun");
        Student s2 = new Student(102, "Priya");
        Student s3 = new Student(103, "Kavin");
        Student s4 = new Student(104, "Meena");

        s1.display();
        s2.display();
        s3.display();
        s4.display();

        System.out.println("Total Registrations: " + Student.getTotalRegistrations());
    }
}
