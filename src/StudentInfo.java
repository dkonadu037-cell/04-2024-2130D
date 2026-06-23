import java.util.Scanner;

public class StudentInfo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Variables with appropriate data types
        String fullName;
        String indexNumber;
        int age;
        char gender;
        String department;
        int level;
        double gpa;

        // Collecting input
        System.out.print("Enter Full Name: ");
        fullName = input.nextLine();

        System.out.print("Enter Index Number: ");
        indexNumber = input.nextLine();

        System.out.print("Enter Age: ");
        age = Integer.parseInt(input.nextLine().trim());

        System.out.print("Enter Gender (M/F): ");
        gender = input.nextLine().trim().charAt(0);

        System.out.print("Enter Department: ");
        department = input.nextLine();

        System.out.print("Enter Level: ");
        level = Integer.parseInt(input.nextLine().trim());

        System.out.print("Enter GPA: ");
        gpa = Double.parseDouble(input.nextLine().trim());

        // Determine adult status
        String adultStatus = (age >= 18) ? "YES" : "NO";

        // Determine academic classification based on GPA
        String academicClass;
        if (gpa >= 3.5 && gpa <= 4.0) {
            academicClass = "First Class";
        } else if (gpa >= 3.0 && gpa <= 3.49) {
            academicClass = "Second Class Upper";
        } else if (gpa >= 2.5 && gpa <= 2.99) {
            academicClass = "Second Class Lower";
        } else {
            academicClass = "Pass";
        }

        // Display formatted student profile
        System.out.println("\n===== STUDENT PROFILE =====");
        System.out.println("Name: " + fullName);
        System.out.println("Index: " + indexNumber);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Department: " + department);
        System.out.println("Level: " + level);
        System.out.println("GPA: " + gpa);
        System.out.println("Adult Status: " + adultStatus);
        System.out.println("Academic Class: " + academicClass);
        System.out.println("===========================");

        input.close();
    }
}