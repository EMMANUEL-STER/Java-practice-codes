import java.util.Scanner;

public class GradeCalc {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int total = 0;

        // Loop for 5 subjects
        for (int i = 1; i <= 5; i++) {

            System.out.print("Enter marks for subject " + i + ": ");

            int marks = input.nextInt();

            total = total + marks;
        }

        double average = total / 5.0;

        char grade;

        if (average >= 80) {
            grade = 'A';
        } else if (average >= 70) {
            grade = 'B';
        } else if (average >= 60) {
            grade = 'C';
        } else if (average >= 50) {
            grade = 'D';
        } else {
            grade = 'F';
        }

        System.out.println("Total = " + total);
        System.out.println("Average = " + average);
        System.out.println("Grade = " + grade);

        input.close();
    }
}