package universityplanner;

import java.util.Arrays;
import java.util.List;

public class PerformanceBenchmark {

    private static CoursePlanner generatePlanner(int size) {

        CoursePlanner planner = new CoursePlanner();

        for (int i = 0; i < size; i++) {
            planner.addCourse(new Course(
                    "CS" + i, "Course " + i
            ));
        }

        for (int i = 10; i < size; i++) {
            planner.addPrerequisite(
                    "CS" + (i - 10), "CS" + i
            );

            int next = ((i - 10) / 10) * 10
                    + ((i + 1) % 10);

            planner.addPrerequisite(
                    "CS" + next, "CS" + i
            );
        }

        return planner;
    }

    private static long measure(
            PrerequisiteGraph graph, boolean useDfs
    ) {
        long start = System.nanoTime();

        if (useDfs) {
            CourseAlgorithms.dfsTopologicalSort(graph);
        } else {
            CourseAlgorithms.kahnTopologicalSort(graph);
        }

        return System.nanoTime() - start;
    }

    public static void main(String[] args) {

        int[] sizes = {25, 100, 250, 500, 1000};
        int repetitions = 7;

        System.out.println("Performance Evaluation");
        System.out.println("Courses,DFS_ms,Kahn_ms");

        for (int size : sizes) {

            CoursePlanner planner = generatePlanner(size);
            PrerequisiteGraph graph = planner.getGraph();

            // Warm up both algorithms.
            for (int i = 0; i < 3; i++) {
                CourseAlgorithms.dfsTopologicalSort(graph);
                CourseAlgorithms.kahnTopologicalSort(graph);
            }

            long[] dfsTimes = new long[repetitions];
            long[] kahnTimes = new long[repetitions];

            for (int i = 0; i < repetitions; i++) {

                if (i % 2 == 0) {
                    dfsTimes[i] = measure(graph, true);
                    kahnTimes[i] = measure(graph, false);
                } else {
                    kahnTimes[i] = measure(graph, false);
                    dfsTimes[i] = measure(graph, true);
                }
            }

            Arrays.sort(dfsTimes);
            Arrays.sort(kahnTimes);

            double dfsMs =
                    dfsTimes[repetitions / 2] / 1_000_000.0;

            double kahnMs =
                    kahnTimes[repetitions / 2] / 1_000_000.0;

            System.out.printf(
                    java.util.Locale.US,
                    "%d,%.4f,%.4f%n",
                    size, dfsMs, kahnMs
            );
        }
    }
}