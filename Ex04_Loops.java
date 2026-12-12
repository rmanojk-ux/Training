// 4. Loops repeat code. "for" is used when you know how many times.
public class Ex04_Loops {
    public static void main(String[] args) {
        // Count down from 5.
        for (int i = 5; i >= 1; i--) {
            System.out.println(i + "...");
        }
        System.out.println("Go!");

        // Add up the numbers 1 to 10.
        int sum = 0;
        for (int n = 1; n <= 10; n++) {
            sum += n;
        }
        System.out.println("Sum of 1 to 10 = " + sum);

        // "while" repeats until a condition is false.
        double distance = 6;
        int steps = 0;
        while (distance < 100) {
            distance *= 2;               // double the distance each time
            steps++;
        }
        System.out.println("Reached " + distance + " inches after " + steps + " doublings");
    }
}
