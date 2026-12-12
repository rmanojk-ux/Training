// 6. Methods (functions) let you reuse code and give it a name.
public class Ex06_Methods {

    // Convert encoder ticks to inches.
    static double ticksToInches(int ticks, double ticksPerInch) {
        return ticks / ticksPerInch;
    }

    // Keep a value between a minimum and a maximum.
    static double clamp(double value, double min, double max) {
        if (value < min) return min;
        if (value > max) return max;
        return value;
    }

    public static void main(String[] args) {
        double inches = ticksToInches(950, 47.5);
        System.out.println("950 ticks = " + inches + " inches");

        System.out.println("Power 1.4 limited to " + clamp(1.4, -1, 1));
        System.out.println("Power -0.2 limited to " + clamp(-0.2, -1, 1));
    }
}
