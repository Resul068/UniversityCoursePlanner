package universityplanner;

public class Main {

    public static void main(String[] args) {

        CoursePlanner planner =
                DatasetGenerator.createPlanner();

        ConsoleMenu menu = new ConsoleMenu(planner);

        menu.run();
    }
}
