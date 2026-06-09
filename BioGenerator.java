import java.util.Scanner;

public class BioGenerator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Ask the user for details
        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.print("Enter your age: ");
        int age = input.nextInt();
        input.nextLine(); // clear buffer

        System.out.print("Enter your programme: ");
        String programme = input.nextLine();

        System.out.print("Enter your favourite subject: ");
        String favSubject = input.nextLine();

        System.out.print("Enter a fun fact about yourself: ");
        String funFact = input.nextLine();

        // Calculate birth year
        int birthYear = 2025 - age;

        // Display bio card
        System.out.println("\n==============================");
        System.out.println("        STUDENT BIO CARD      ");
        System.out.println("==============================");

        System.out.println("Name      : " + name);
        System.out.println("Age       : " + age + " (Born: " + birthYear + ")");
        System.out.println("Programme : " + programme);
        System.out.println("Fav Subj  : " + favSubject);
        System.out.println("Fun Fact  : " + funFact);

        System.out.println("==============================");

        input.close();
    }
}