// 8. ArrayList is a list that can grow and shrink (unlike an array).
import java.util.ArrayList;

public class Ex08_ArrayList {
    public static void main(String[] args) {
        ArrayList<String> tasks = new ArrayList<>();

        tasks.add("Charge batteries");
        tasks.add("Test autonomous");
        tasks.add("Pack the toolbox");

        System.out.println("Tasks: " + tasks.size());
        for (String task : tasks) {
            System.out.println("- " + task);
        }

        tasks.remove("Charge batteries");        // done!
        System.out.println("After removing one: " + tasks);
        System.out.println("Still need to test autonomous? " + tasks.contains("Test autonomous"));
    }
}
