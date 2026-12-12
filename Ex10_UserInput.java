// 10. Read what the user types with Scanner, and check it before using it.
import java.util.Scanner;

public class Ex10_UserInput {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter a distance in inches: ");
        if (keyboard.hasNextDouble()) {
            double inches = keyboard.nextDouble();
            System.out.printf("%.1f inches = %.1f cm = %.0f mm%n", inches, inches * 2.54, inches * 25.4);
        } else {
            System.out.println("That is not a number. Please run the program again.");
        }
    }
}
