// 1. Abada Emmanuel - 01242902B
// 2. Dakey Kelvin Kojo - 01241471B
// 3. Lartey Richmond - 01241423B
// 4. Andrew Agyei Darko - 01243236B
// 5. Wilberg Mantey Narteh - 01242129B

public class Main {

        public static void main(String[] args) {

                Student student1 = new Student(
                                "Abada Emmanuel",
                                "01242902B",
                                new double[] { 85, 78, 90 });

                Student student2 = new Student(
                                "Dakey Kelvin Kojo",
                                "01241471B",
                                new double[] { 70, 68, 75 });

                Student student3 = new Student(
                                "Lartey Richmond",
                                "01241423B",
                                new double[] { 50, 45, 60 });

                Student student4 = new Student(
                                "Andrew Agyei Darko",
                                "01243236B",
                                new double[] { 88, 92, 81 });

                Student student5 = new Student(
                                "Wilberg Mantey Narteh",
                                "01242129B",
                                new double[] { 65, 72, 70 });

                Student[] students = { student1, student2, student3, student4, student5 };

                for (Student s : students) {
                        s.displayReport();
                }
        }
}