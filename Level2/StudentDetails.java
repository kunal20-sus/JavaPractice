import java.util.Scanner;

public class StudentDetails {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = input.nextLine();

        System.out.print("Enter Roll Number: ");
        int rollNumber = input.nextInt();

        System.out.print("Enter Percentage: ");
        double percent = input.nextDouble();

        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Percentage: " + percent);
    }
}