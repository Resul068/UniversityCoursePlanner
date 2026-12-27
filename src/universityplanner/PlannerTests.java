package universityplanner;

import java.util.List;
import java.util.Set;

public class PlannerTests {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    private static CoursePlanner createTestPlanner() {
        CoursePlanner planner = new CoursePlanner();

        planner.addCourse(new Course("CS101", "Programming"));
        planner.addCourse(new Course("CS201", "Data Structures"));
        planner.addCourse(new Course("CS301", "Algorithms"));

        planner.addPrerequisite("CS101", "CS201");
        planner.addPrerequisite("CS201", "CS301");

        return planner;
    }

    private static boolean validOrder(
            CoursePlanner planner, List<String> order
    ) {
        if (order.size() != planner.getCourseCount()) {
            return false;
        }

        if (Set.copyOf(order).size() != order.size()) {
            return false;
        }

        for (String code : planner.getGraph().getCourseCodes()) {
            int courseIndex = order.indexOf(code);

            if (courseIndex < 0) {
                return false;
            }

            for (String prerequisite :
                    planner.getPrerequisites(code)) {

                int prerequisiteIndex = order.indexOf(prerequisite);

                if (prerequisiteIndex < 0
                        || prerequisiteIndex >= courseIndex) {
                    return false;
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {

        CoursePlanner planner = createTestPlanner();

        check("Course count",
                planner.getCourseCount() == 3);

        check("Find existing course",
                planner.findCourse("CS201") != null);

        check("Find unknown course",
                planner.findCourse("XX999") == null);

        check("Reject duplicate course",
                !planner.addCourse(new Course(
                        "CS101", "Duplicate"
                )));

        check("Reject unknown prerequisite",
                !planner.addPrerequisite("XX999", "CS101"));

        check("Reject duplicate prerequisite",
                !planner.addPrerequisite("CS101", "CS201"));

        check("DFS produces valid order",
                validOrder(planner,
                        CourseAlgorithms.dfsTopologicalSort(
                                planner.getGraph())));

        check("Kahn produces valid order",
                validOrder(planner,
                        CourseAlgorithms.kahnTopologicalSort(
                                planner.getGraph())));

        List<Course> eligible = planner.getEligibleCourses(
                Set.of("CS101")
        );

        check("Eligibility check",
                eligible.size() == 1
                        && eligible.get(0).getCode().equals("CS201"));

        planner.addPrerequisite("CS301", "CS101");

        check("Cycle detection",
                !CourseAlgorithms.findCycle(
                        planner.getGraph()).isEmpty());

        boolean cycleRejected = false;

        try {
            CourseAlgorithms.kahnTopologicalSort(
                    planner.getGraph());
        } catch (IllegalStateException e) {
            cycleRejected = true;
        }

        check("Kahn rejects cycle", cycleRejected);

        planner.removeCourse("CS201");

        check("Remove course and related edges",
                planner.findCourse("CS201") == null
                        && planner.getPrerequisites("CS301").isEmpty()
                        && planner.getCourseCount() == 2);

        CoursePlanner empty = new CoursePlanner();

        check("Empty graph",
                CourseAlgorithms.kahnTopologicalSort(
                        empty.getGraph()).isEmpty());

        System.out.println();
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);

        if (failed > 0) {
            throw new AssertionError("Some tests failed.");
        }
    }
}