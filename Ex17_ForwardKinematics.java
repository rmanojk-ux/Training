package com.example.training;

// 17. Going the other way: from how far each wheel turned, work out how the robot moved.
// This is the basis of drive-encoder odometry for a mecanum robot.
// Inputs are the distance each wheel travelled, in inches.
public class Ex17_ForwardKinematics {

    static final double HALF_TRACK_IN = 6.0;        // centre to the left/right wheels (measure yours)
    static final double HALF_BASE_IN = 6.0;         // centre to the front/back wheels (measure yours)

    // Returns {forward inches, right inches, clockwise radians}.
    static double[] robotMotion(double fl, double fr, double bl, double br) {
        double forward = (fl + fr + bl + br) / 4;
        double right = (fl - fr - bl + br) / 4;
        double clockwise = (fl - fr + bl - br) / 4 / (HALF_TRACK_IN + HALF_BASE_IN);
        return new double[] {forward, right, clockwise};
    }

    static void show(String label, double fl, double fr, double bl, double br) {
        double[] m = robotMotion(fl, fr, bl, br);
        System.out.printf("%-14s forward %6.2f in, right %6.2f in, turn %6.3f rad (clockwise)%n",
                label, m[0], m[1], m[2]);
    }

    public static void main(String[] args) {
        show("All forward", 10, 10, 10, 10);
        show("Strafe right", 10, -10, -10, 10);
        show("Spin clockwise", 10, -10, 10, -10);
    }
}
