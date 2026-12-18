package com.example.training;

// 15. Mecanum robots usually strafe a little slower than they drive forward.
// Many teams multiply the strafe command by a number slightly above 1 to even this out.
// Measure your own robot to find the right number.
public class Ex15_StrafeMultiplier {

    static final double STRAFE_MULTIPLIER = 1.1;    // tune on the real robot

    public static void main(String[] args) {
        double axial = 0.4;
        double lateral = 0.5;
        double yaw = 0.0;

        double boosted = lateral * STRAFE_MULTIPLIER;

        double[] plain = Ex12_Normalize.normalize(Ex11_MecanumMath.wheelPowers(axial, lateral, yaw));
        double[] corrected = Ex12_Normalize.normalize(Ex11_MecanumMath.wheelPowers(axial, boosted, yaw));

        System.out.println("Without multiplier: " + java.util.Arrays.toString(plain));
        System.out.println("With multiplier:    " + java.util.Arrays.toString(corrected));
        System.out.println("Strafe command went from " + lateral + " to " + boosted);
    }
}
