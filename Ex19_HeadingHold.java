package com.example.training;

// 19. Holding a heading while strafing. The robot gets pushed off course, so we turn
// a little in proportion to the error (a "P controller"). The more it is off, the harder we correct.
// Heading is in degrees, counter-clockwise positive. Yaw command is clockwise positive.
public class Ex19_HeadingHold {

    static final double P_GAIN = 0.02;              // tune on the real robot

    static double yawCorrection(double targetDeg, double headingDeg) {
        double error = targetDeg - headingDeg;      // positive error = need to turn counter-clockwise
        double yaw = -error * P_GAIN;               // so the clockwise command is negative
        return Math.max(-1, Math.min(1, yaw));
    }

    public static void main(String[] args) {
        double heading = 10;                        // pushed 10 degrees off
        double dt = 0.1;
        double turnRateAtFullYaw = 90;              // degrees per second (made-up number)

        System.out.println("Target heading 0, starting at 10 degrees off:");
        for (int step = 0; step <= 20; step++) {
            double yaw = yawCorrection(0, heading);
            if (step % 4 == 0) {
                System.out.printf("t = %.1f s   heading = %6.2f deg   yaw command = %5.3f%n", step * dt, heading, yaw);
            }
            heading += -yaw * turnRateAtFullYaw * dt;   // clockwise yaw lowers the heading
        }
    }
}
