package com.example.training;

// 18. Jumping straight to full power can make the wheels slip.
// A "slew rate limiter" lets the power change by only a small step each loop.
public class Ex18_SlewLimiter {

    static double limit(double current, double target, double maxStep) {
        double change = target - current;
        if (change > maxStep) change = maxStep;
        if (change < -maxStep) change = -maxStep;
        return current + change;
    }

    public static void main(String[] args) {
        double power = 0;
        double target = 1.0;
        System.out.println("Target is 1.0, max change per loop is 0.25");
        for (int loop = 1; loop <= 6; loop++) {
            power = limit(power, target, 0.25);
            System.out.printf("loop %d: power = %.2f%n", loop, power);
        }
        target = 0;
        System.out.println("Now the driver lets go (target 0):");
        for (int loop = 7; loop <= 10; loop++) {
            power = limit(power, target, 0.25);
            System.out.printf("loop %d: power = %.2f%n", loop, power);
        }
    }
}
