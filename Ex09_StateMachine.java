// 9. An enum names a fixed set of choices, and switch picks what to do for each one.
// Robot autonomous programs are often written exactly like this.
public class Ex09_StateMachine {

    enum Step { DRIVE, TURN, SHOOT, DONE }

    public static void main(String[] args) {
        Step step = Step.DRIVE;

        while (step != Step.DONE) {
            switch (step) {
                case DRIVE:
                    System.out.println("Driving forward 24 inches");
                    step = Step.TURN;
                    break;
                case TURN:
                    System.out.println("Turning to face the target");
                    step = Step.SHOOT;
                    break;
                case SHOOT:
                    System.out.println("Spinning up and shooting");
                    step = Step.DONE;
                    break;
                default:
                    break;
            }
        }
        System.out.println("Autonomous finished.");
    }
}
