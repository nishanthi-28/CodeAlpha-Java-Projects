import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();

        while (true) {

            System.out.println("\n========== Student Grade Tracker ==========");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Summary Report");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Roll Number: ");
                    int roll = sc.nextInt();

                    int[] marks = new int[5];

                    String[] subjects = {
                            "Java",
                            "Python",
                            "DBMS",
                            "Cloud",
                            "Operating System"
                    };

                    for (int i = 0; i < 5; i++) {
                        System.out.print("Enter marks in " + subjects[i] + ": ");
                        marks[i] = sc.nextInt();
                    }

                    Student student = new Student(name, roll, marks);

                    students.add(student);

                    System.out.println("Student Added Successfully!");

                    break;

                case 2:

                    if (students.isEmpty()) {
                        System.out.println("No student records found.");
                    } else {
                        for (Student s : students) {
                            s.displayStudent();
                        }
                    }

                    break;

                case 3:

                    if (students.isEmpty()) {
                        System.out.println("No data available.");
                        break;
                    }

                    double totalAverage = 0;
                    Student topper = students.get(0);

                    for (Student s : students) {

                        totalAverage += s.average;

                        if (s.total > topper.total) {
                            topper = s;
                        }
                    }

                    System.out.println("\n========== SUMMARY ==========");
                    System.out.println("Total Students : " + students.size());
                    System.out.printf("Class Average : %.2f\n", totalAverage / students.size());
                    System.out.println("Topper : " + topper.name);
                    System.out.println("Top Marks : " + topper.total);
                    System.out.println("=============================");

                    break;

                case 4:

                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice!");

            }

        }

    }

}