class Examination {
    protected String studentName;

    Examination(String studentName) {
        this.studentName = studentName;
    }

    public double calculateResult() {
        return 0.0;
    }

    public static void examinationType() {
        System.out.println("General Examination");
    }

    void display() {
        System.out.println(studentName + " Result: " + calculateResult());
    }
}

class TheoryExamination extends Examination {
    private double writtenMarks;
    private double internalMarks;

    TheoryExamination(String name, double writtenMarks, double internalMarks) {
        super(name);
        this.writtenMarks = writtenMarks;
        this.internalMarks = internalMarks;
    }

    @Override
    public double calculateResult() {
        return writtenMarks * 0.80 + internalMarks * 0.20;
    }

    public static void examinationType() {
        System.out.println("Theory Examination");
    }
}

class PracticalExamination extends Examination {
    private double practicalMarks;
    private double vivaMarks;

    PracticalExamination(String name, double practicalMarks, double vivaMarks) {
        super(name);
        this.practicalMarks = practicalMarks;
        this.vivaMarks = vivaMarks;
    }

    @Override
    public double calculateResult() {
        return practicalMarks * 0.60 + vivaMarks * 0.40;
    }
}

class ProjectExamination extends Examination {
    private double projectMarks;
    private double presentationMarks;

    ProjectExamination(String name, double projectMarks, double presentationMarks) {
        super(name);
        this.projectMarks = projectMarks;
        this.presentationMarks = presentationMarks;
    }

    @Override
    public double calculateResult() {
        return projectMarks * 0.70 + presentationMarks * 0.30;
    }
}

public class Q03_ExaminationResultPolymorphism {
    public static void main(String[] args) {
        Examination[] examinations = {
            new TheoryExamination("Arun", 90, 80),
            new PracticalExamination("Priya", 85, 95),
            new ProjectExamination("Kavin", 92, 88)
        };

        for (Examination examination : examinations) {
            examination.display();
        }

        Examination e = new TheoryExamination("Meena", 80, 90);
        System.out.println("\\nResult through Examination reference: " + e.calculateResult());

        System.out.println("\\nStatic method hiding:");
        Examination.examinationType();
        TheoryExamination.examinationType();

        System.out.println("A final method cannot be overridden. Constructors cannot be overridden.");
        System.out.println("Overridden instance method selection depends on the actual object type.");
    }
}
