public class Student {

    private String name;
    private String indexNumber;
    private double[] marks;

    public Student(String name, String indexNumber, double[] marks) {
        this.name = name;
        this.indexNumber = indexNumber;
        this.marks = marks;
    }

    public double getAverage() {
        double sum = 0;

        for (double mark : marks) {
            sum += mark;
        }

        return sum / marks.length;
    }

    public String getGrade() {
        double average = getAverage();

        if (average >= 80) {
            return "A";
        } else if (average >= 70) {
            return "B";
        } else if (average >= 60) {
            return "C";
        } else if (average >= 50) {
            return "D";
        } else {
            return "F";
        }
    }

    public void displayReport() {
        System.out.println("===== STUDENT REPORT =====");
        System.out.println("Name: " + name);
        System.out.println("Index Number: " + indexNumber);

        System.out.println("Marks:");
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Subject " + (i + 1) + ": " + marks[i]);
        }

        System.out.println("Average: " + getAverage());
        System.out.println("Grade: " + getGrade());
        System.out.println();
    }
}