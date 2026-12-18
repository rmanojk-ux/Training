package com.example.training;

// 11. The mecanum formula: three driver commands become four wheel powers.
//   axial   = forward (+) / backward (-)
//   lateral = strafe right (+) / left (-)
//   yaw     = turn clockwise (+) / counter-clockwise (-)
public class Ex11_MecanumMath {

    static double[] wheelPowers(double axial, double lateral, double yaw) {
        double frontLeft  = axial + lateral + yaw;
        double frontRight = axial - lateral - yaw;
        double backLeft   = axial - lateral + yaw;
        double backRight  = axial + lateral - yaw;
        return new double[] {frontLeft, frontRight, backLeft, backRight};
    }

    static void show(String move, double axial, double lateral, double yaw) {
        double[] p = wheelPowers(axial, lateral, yaw);
        System.out.printf("%-18s FL %5.2f   FR %5.2f   BL %5.2f   BR %5.2f%n", move, p[0], p[1], p[2], p[3]);
    }

    public static void main(String[] args) {
        show("Forward", 1, 0, 0);
        show("Backward", -1, 0, 0);
        show("Strafe right", 0, 1, 0);
        show("Strafe left", 0, -1, 0);
        show("Turn clockwise", 0, 0, 1);
        show("Turn counter-cw", 0, 0, -1);
        show("Forward + right", 1, 1, 0);
    }
}
