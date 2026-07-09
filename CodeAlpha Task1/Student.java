public class Student {

    String name;
    int rollNo;
    int[] marks;
    int total;
    double average;
    int highest;
    int lowest;

    public Student(String name, int rollNo, int[] marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;

        calculateResult();
    }

    public void calculateResult() {

        total = 0;
        highest = marks[0];
        lowest = marks[0];

        for (int mark : marks) {
            total += mark;

            if (mark > highest)
                highest = mark;

            if (mark < lowest)
                lowest = mark;
        }

        average = (double) total / marks.length;
    }

    public void displayStudent() {

        System.out.println("--------------------------------");
        System.out.println("Name : " + name);
        System.out.println("Roll No : " + rollNo);

        System.out.println("Marks:");

        String[] subjects = {
                "Java",
                "Python",
                "DBMS",
                "Cloud",
                "Operating System"
        };

        for (int i = 0; i < marks.length; i++) {
            System.out.println(subjects[i] + " : " + marks[i]);
        }

        System.out.println("Total : " + total);
        System.out.printf("Average : %.2f\n", average);
        System.out.println("Highest : " + highest);
        System.out.println("Lowest : " + lowest);
        System.out.println("--------------------------------");
    }
}