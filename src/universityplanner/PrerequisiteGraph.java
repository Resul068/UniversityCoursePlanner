package universityplanner;

import edu.princeton.cs.algs4.Digraph;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

public class PrerequisiteGraph {

    private final ArrayList<String> vertices;
    private final Set<Edge> edges;

    private record Edge(String from, String to) {
    }

    public PrerequisiteGraph() {
        vertices = new ArrayList<>();
        edges = new LinkedHashSet<>();
    }

    public void addCourse(String code) {
        if (!vertices.contains(code)) {
            vertices.add(code);
        }
    }

    public boolean removeCourse(String code) {
        if (!vertices.remove(code)) {
            return false;
        }

        edges.removeIf(edge ->
                edge.from().equals(code)
                        || edge.to().equals(code));

        return true;
    }

    public boolean addPrerequisite(
            String prerequisite, String course
    ) {
        if (!vertices.contains(prerequisite)
                || !vertices.contains(course)) {
            return false;
        }

        return edges.add(new Edge(prerequisite, course));
    }

    public boolean removePrerequisite(
            String prerequisite, String course
    ) {
        return edges.remove(new Edge(prerequisite, course));
    }

    public ArrayList<String> getPrerequisites(String course) {
        ArrayList<String> result = new ArrayList<>();

        for (Edge edge : edges) {
            if (edge.to().equals(course)) {
                result.add(edge.from());
            }
        }

        return result;
    }

    public Digraph toDigraph() {
        Digraph graph = new Digraph(vertices.size());

        for (Edge edge : edges) {
            int from = vertices.indexOf(edge.from());
            int to = vertices.indexOf(edge.to());

            graph.addEdge(from, to);
        }

        return graph;
    }

    public String getCourseCode(int vertex) {
        return vertices.get(vertex);
    }

    public int getVertex(String code) {
        return vertices.indexOf(code);
    }
    public ArrayList<String> getCourseCodes() {
        return new ArrayList<>(vertices);
    }
}