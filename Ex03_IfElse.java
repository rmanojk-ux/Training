// 3. Making decisions with if / else if / else.
public class Ex03_IfElse {
    public static void main(String[] args) {
        double batteryVolts = 12.1;

        if (batteryVolts >= 12.5) {
            System.out.println("Battery is full. Good to go.");
        } else if (batteryVolts >= 11.5) {
            System.out.println("Battery is okay, but charge it soon.");
        } else {
            System.out.println("Battery is low. Swap it now.");
        }

        // Combine tests with && (and) and || (or).
        boolean driverReady = true;
        if (batteryVolts >= 11.5 && driverReady) {
            System.out.println("Cleared to start the match.");
        }
    }
}
