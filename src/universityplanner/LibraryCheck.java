package universityplanner;

import edu.princeton.cs.algs4.Digraph;

public class LibraryCheck {

    public static void main(String[] args) {

        Digraph graph = new Digraph(3);

        graph.addEdge(0, 1);
        graph.addEdge(1, 2);

        System.out.println(graph);
    }
}