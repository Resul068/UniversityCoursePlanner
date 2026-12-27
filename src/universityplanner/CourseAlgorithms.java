package universityplanner;

import edu.princeton.cs.algs4.DepthFirstOrder;
import edu.princeton.cs.algs4.Digraph;
import edu.princeton.cs.algs4.DirectedCycle;
import edu.princeton.cs.algs4.Queue;

import java.util.ArrayList;
import java.util.List;

public class CourseAlgorithms {

    public static List<String> findCycle(
            PrerequisiteGraph graph
    ) {
        Digraph digraph = graph.toDigraph();
        DirectedCycle cycle = new DirectedCycle(digraph);

        List<String> result = new ArrayList<>();

        if (cycle.hasCycle()) {
            for (int vertex : cycle.cycle()) {
                result.add(graph.getCourseCode(vertex));
            }
        }

        return result;
    }

    public static List<String> dfsTopologicalSort(
            PrerequisiteGraph graph
    ) {
        Digraph digraph = graph.toDigraph();
        DirectedCycle cycle = new DirectedCycle(digraph);

        if (cycle.hasCycle()) {
            throw new IllegalStateException(
                    "A valid order cannot be generated because "
                            + "the graph contains a cycle."
            );
        }

        DepthFirstOrder dfs = new DepthFirstOrder(digraph);

        List<String> result = new ArrayList<>();

        for (int vertex : dfs.reversePost()) {
            result.add(graph.getCourseCode(vertex));
        }

        return result;
    }

    public static List<String> kahnTopologicalSort(
            PrerequisiteGraph graph
    ) {
        Digraph digraph = graph.toDigraph();
        int vertexCount = digraph.V();

        int[] indegree = new int[vertexCount];

        // Count incoming edges for each vertex.
        for (int vertex = 0; vertex < vertexCount; vertex++) {
            for (int neighbor : digraph.adj(vertex)) {
                indegree[neighbor]++;
            }
        }

        Queue<Integer> queue = new Queue<>();

        // Add vertices with no prerequisites.
        for (int vertex = 0; vertex < vertexCount; vertex++) {
            if (indegree[vertex] == 0) {
                queue.enqueue(vertex);
            }
        }

        List<String> result = new ArrayList<>();

        // Process available courses.
        while (!queue.isEmpty()) {
            int current = queue.dequeue();

            result.add(graph.getCourseCode(current));

            for (int neighbor : digraph.adj(current)) {
                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    queue.enqueue(neighbor);
                }
            }
        }

        // A cycle prevents some vertices from being processed.
        if (result.size() != vertexCount) {
            throw new IllegalStateException(
                    "A valid order cannot be generated because "
                            + "the graph contains a cycle."
            );
        }

        return result;
    }
}