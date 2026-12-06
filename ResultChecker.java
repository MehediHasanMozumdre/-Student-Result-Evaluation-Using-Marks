import java.util.Scanner;

public class ResultChecker {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int marks;

        System.out.print("Enter obtained marks: ");
        marks = input.nextInt();

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid Marks");
        }
        else if (marks >= 33) {
            System.out.println("Result: PASS");
        }
        else {
            System.out.println("Result: FAIL");
        }

        input.close();
    }
}

