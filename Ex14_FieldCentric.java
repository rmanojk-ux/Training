package com.example.training;

// 14. Field-centric driving: pushing the stick "forward" always means away from the driver,
// no matter which way the robot faces. We rotate the stick by the robot heading.
// Heading is in degrees, counter-clockwise positive, 0 = how the robot started.
public class Ex14_FieldCentric {

    // Returns {axial, lateral} in the ROBOT's own frame.
    static double[] toRobotFrame(double axial, double lateral, double headingDeg) {
        double h = Math.toRadians(-headingDeg);
        double rotLateral = lateral * Math.cos(h) - axial * Math.sin(h);
        double rotAxial   = lateral * Math.sin(h) + axial * Math.cos(h);
        return new double[] {rotAxial, rotLateral};
    }

    public static void main(String[] args) {
        System.out.println("Stick pushed fully forward (field direction):");
        double[] headings = {0, 90, 180, -90};
        for (double heading : headings) {
            double[] r = toRobotFrame(1, 0, heading);
            System.out.printf("robot heading %5.0f deg -> axial %5.2f, lateral %5.2f%n", heading, r[0], r[1]);
        }
        System.out.println("(At 90 deg the robot faces left, so it must strafe right to go field-forward.)");
    }
}
