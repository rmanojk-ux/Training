// 5. Arrays hold several values of the same type.
public class Ex05_Arrays {
    public static void main(String[] args) {
        double[] motorPowers = {0.5, -0.3, 0.8, 1.0};

        double biggest = 0;
        double total = 0;
        for (int i = 0; i < motorPowers.length; i++) {
            System.out.println("Motor " + i + " power = " + motorPowers[i]);
            total += motorPowers[i];
            if (Math.abs(motorPowers[i]) > biggest) {
                biggest = Math.abs(motorPowers[i]);
            }
        }

        System.out.println("Average power: " + total / motorPowers.length);
        System.out.println("Largest power (ignoring direction): " + biggest);
    }
}
