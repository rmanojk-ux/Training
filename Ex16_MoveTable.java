package com.example.training;

// 16. An enum can store a pattern for each kind of move.
// Each number is the direction (+1 forward, -1 backward) of one wheel.
public class Ex16_MoveTable {

    enum Move {
        FORWARD(1, 1, 1, 1),
        BACKWARD(-1, -1, -1, -1),
        STRAFE_RIGHT(1, -1, -1, 1),
        STRAFE_LEFT(-1, 1, 1, -1),
        TURN_CLOCKWISE(1, -1, 1, -1),
        TURN_COUNTER_CLOCKWISE(-1, 1, -1, 1);

        final int frontLeft, frontRight, backLeft, backRight;

        Move(int frontLeft, int frontRight, int backLeft, int backRight) {
            this.frontLeft = frontLeft;
            this.frontRight = frontRight;
            this.backLeft = backLeft;
            this.backRight = backRight;
        }
    }

    static String sign(int value) {
        return value > 0 ? "+" : "-";
    }

    public static void main(String[] args) {
        System.out.println("Move                      FL FR BL BR");
        for (Move move : Move.values()) {
            System.out.printf("%-24s  %s  %s  %s  %s%n", move,
                    sign(move.frontLeft), sign(move.frontRight), sign(move.backLeft), sign(move.backRight));
        }
    }
}
