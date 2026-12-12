// 7. Classes and objects: group data (fields) and actions (methods) together.
class Motor {
    String name;
    double power;

    Motor(String name) {
        this.name = name;
        this.power = 0;
    }

    void setPower(double newPower) {
        // Never allow more than full power in either direction.
        power = Math.max(-1, Math.min(1, newPower));
    }

    void stop() {
        power = 0;
    }

    String describe() {
        return name + " is running at " + power;
    }
}

public class Ex07_Classes {
    public static void main(String[] args) {
        Motor flywheel = new Motor("flywheel");
        Motor intake = new Motor("intake");

        flywheel.setPower(1.5);          // too high, so it is limited to 1.0
        intake.setPower(-0.4);

        System.out.println(flywheel.describe());
        System.out.println(intake.describe());

        intake.stop();
        System.out.println(intake.describe());
    }
}
