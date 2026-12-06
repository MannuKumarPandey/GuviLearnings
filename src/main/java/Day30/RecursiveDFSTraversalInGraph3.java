package Day30;
import java.util.*;

public class RecursiveDFSTraversalInGraph3 {

    private int vertices;
    private List<List<Integer>> graph;

    public RecursiveDFSTraversalInGraph3(int vertices) {

        this.vertices = vertices;
        this.graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }
    }

    // Add edge for an undirected graph
    public void addEdge(int source, int destination) {

        graph.get(source).add(destination);
        graph.get(destination).add(source);
    }

    // Starting point of DFS
    public void dfs(int start) {

        boolean[] visited = new boolean[vertices];

        dfsRecursive(start, visited);
    }

    // Recursive DFS implementation
    private void dfsRecursive(int current, boolean[] visited) {

        visited[current] = true;

        System.out.print(current + " ");

        for (int neighbour : graph.get(current)) {

            if (!visited[neighbour]) {

                dfsRecursive(neighbour, visited);
            }
        }
    }

    public static void main(String[] args) {

        /*
                     0
                   /   \
                  1     2
                 / \   / \
                3   4-5   6
        */

        RecursiveDFSTraversalInGraph3 graph = new RecursiveDFSTraversalInGraph3(7);

        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(1, 4);
        graph.addEdge(2, 5);
        graph.addEdge(2, 6);
        graph.addEdge(4, 5);

        System.out.println("Recursive DFS Traversal:");

        graph.dfs(0);
    }
}