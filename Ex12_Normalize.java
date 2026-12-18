package com.example.training;

// 12. Normalizing: motor power can never be more than 1.
// If the formula gives a bigger number, divide ALL four wheels by the biggest one.
// That keeps the ratio between the wheels, so the robot still goes in the right direction.
public class Ex12_Normalize {

    static double[] normalize(double[] powers) {
        double largest = 1.0;                       // only scale down, never up
        for (double p : powers) {
            largest = Math.max(largest, Math.abs(p));
        }
        double[] result = new double[powers.length];
        for (int i = 0; i < powers.length; i++) {
            result[i] = powers[i] / largest;
        }
        return result;
    }

    public static void main(String[] args) {
        // Full forward, full strafe and full turn at once is too much for the motors.
        double[] raw = Ex11_MecanumMath.wheelPowers(1, 1, 1);
        double[] fixed = normalize(raw);

        System.out.println("Before: " + java.util.Arrays.toString(raw));
        System.out.println("After:  " + java.util.Arrays.toString(fixed));
    }
}
