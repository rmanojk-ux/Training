package com.example.training;

// 20. A tiny simulator that puts it all together: commands in, robot position out.
// Field axes: heading 0 faces +x, counter-clockwise is positive, +y is to the left of that.
public class Ex20_DriveSimulation {

    static double x = 0, y = 0, headingDeg = 0;

    static final double MAX_SPEED_IN_PER_S = 50;    // made-up numbers: use your robot's
    static final double STRAFE_EFFICIENCY = 0.9;    // strafing is a little slower
    static final double MAX_TURN_DEG_PER_S = 180;

    static void run(String name, double axial, double lateral, double yaw, double seconds) {
        double dt = 0.01;
        for (double t = 0; t < seconds; t += dt) {
            double h = Math.toRadians(headingDeg);
            double forwardSpeed = axial * MAX_SPEED_IN_PER_S;
            double rightSpeed = lateral * MAX_SPEED_IN_PER_S * STRAFE_EFFICIENCY;
            // forward is (cos h, sin h). Right of that is (sin h, -cos h).
            x += (forwardSpeed * Math.cos(h) + rightSpeed * Math.sin(h)) * dt;
            y += (forwardSpeed * Math.sin(h) - rightSpeed * Math.cos(h)) * dt;
            headingDeg += -yaw * MAX_TURN_DEG_PER_S * dt;   // clockwise yaw lowers the heading
        }
        System.out.printf("%-26s -> x %6.1f   y %6.1f   heading %6.1f deg%n", name, x, y, headingDeg);
    }

    public static void main(String[] args) {
        run("Forward half power, 1 s", 0.5, 0, 0, 1.0);
        run("Strafe right half, 1 s", 0, 0.5, 0, 1.0);
        run("Turn counter-cw half, 0.5 s", 0, 0, -0.5, 0.5);
        run("Forward half power, 1 s", 0.5, 0, 0, 1.0);
    }
}
