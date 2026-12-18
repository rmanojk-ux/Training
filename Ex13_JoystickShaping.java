package com.example.training;

// 13. Joysticks never rest at exactly 0, and small movements are hard to control.
// A dead zone ignores tiny values. A curve (cubing) gives finer control at low speed.
public class Ex13_JoystickShaping {

    static double deadZone(double value, double zone) {
        if (Math.abs(value) < zone) {
            return 0;
        }
        // Rescale so the output still reaches 1.0 at full stick.
        return Math.signum(value) * (Math.abs(value) - zone) / (1 - zone);
    }

    static double curve(double value) {
        return value * value * value;               // keeps the sign
    }

    public static void main(String[] args) {
        System.out.println("stick   deadzone   deadzone + curve");
        for (double stick = -1.0; stick <= 1.0001; stick += 0.25) {
            double d = deadZone(stick, 0.05);
            System.out.printf("%5.2f   %8.3f   %8.3f%n", stick, d, curve(d));
        }
        System.out.println("A stick value of 0.02 becomes: " + deadZone(0.02, 0.05));
    }
}
