import java.util.Scanner;

public class StudentGradeTrackers {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n==================================");
            System.out.println("   STUDENT GRADE TRACKER SYSTEM");
            System.out.println("==================================");

            System.out.println("1. Generate Student Report");
            System.out.println("2. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:

                    System.out.print("\nEnter number of students: ");
                    int n = sc.nextInt();

                    sc.nextLine();

                    String[] names = new String[n];
                    double[] marks = new double[n];

                    double total = 0;

                    for(int i = 0; i < n; i++) {

                        System.out.print("\nEnter name of student " + (i + 1) + ": ");
                        names[i] = sc.nextLine();

                        System.out.print("Enter marks of " + names[i] + ": ");
                        marks[i] = sc.nextDouble();

                        sc.nextLine();

                        total = total + marks[i];
                    }

                    double highest = marks[0];
                    double lowest = marks[0];

                    int highestIndex = 0;
                    int lowestIndex = 0;

                    for(int i = 1; i < n; i++) {

                        if(marks[i] > highest) {
                            highest = marks[i];
                            highestIndex = i;
                        }

                        if(marks[i] < lowest) {
                            lowest = marks[i];
                            lowestIndex = i;
                        }
                    }

                    double average = total / n;

                    System.out.println("\n========== STUDENT REPORT ==========");

                    for(int i = 0; i < n; i++) {

                        String grade;

                        if(marks[i] >= 90) {
                            grade = "A";
                        }
                        else if(marks[i] >= 75) {
                            grade = "B";
                        }
                        else if(marks[i] >= 50) {
                            grade = "C";
                        }
                        else {
                            grade = "F";
                        }

                        double percentage = (marks[i] / 500) * 100;

                        System.out.println(
                            "\nName       : " + names[i] +
                            "\nMarks      : " + marks[i] +
                            "\nPercentage : " + percentage + "%" +
                            "\nGrade      : " + grade
                        );
                    }

                    System.out.println("\n==================================");
                    System.out.println("Average Marks : " + average);
                    System.out.println("Topper        : " + names[highestIndex] + " (" + highest + ")");
                    System.out.println("Lowest Scorer : " + names[lowestIndex] + " (" + lowest + ")");
                    System.out.println("==================================");

                    break;

                case 2:

                    System.out.println("\nExiting Program...");
                    System.out.println("Thank You!");

                    break;

                default:

                    System.out.println("\nInvalid Choice!");
            }

        } while(choice != 2);

        sc.close();
    }
}