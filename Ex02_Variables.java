// 2. Variables and maths: store values, then calculate with them.
public class Ex02_Variables {
    public static void main(String[] args) {
        String robotName = "Rover";          // text
        int wheelCount = 4;                  // whole number
        double wheelDiameterIn = 3.78;       // number with a decimal point
        boolean isReady = true;              // true or false

        double circumference = Math.PI * wheelDiameterIn;

        System.out.println("Robot: " + robotName);
        System.out.println("Wheels: " + wheelCount);
        System.out.println("Wheel circumference: " + circumference + " inches");
        System.out.println("Ready to drive? " + isReady);
    }
}
