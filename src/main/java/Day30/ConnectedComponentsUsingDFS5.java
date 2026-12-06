package Day30;

import java.util.*;

public class ConnectedComponentsUsingDFS5 {

    private int vertices;
    private List<List<Integer>> graph;

    public ConnectedComponentsUsingDFS5(int vertices) {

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

    // Recursive Depth First Search
    public void dfs(int current, boolean[] visited) {

        visited[current] = true;
        System.out.print(current + " ");

        for (int neighbour : graph.get(current)) {
            if (!visited[neighbour]) {
                dfs(neighbour, visited);
            }
        }
    }

    // Find and count all connected components
    public int connectedComponents() {

        boolean[] visited = new boolean[vertices];
        int count = 0;
        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                count++;

                System.out.print("Component " + count + ": ");
                dfs(i, visited);
                System.out.println();
            }
        }
        return count;
    }

    public static void main(String[] args) {

        /*
         * Connected Component 1
         *
         *              0
         *            /   \
         *           1     2
         *          / \   / \
         *         3   4-5   6
         *
         * Connected Component 2
         *
         *              7
         *            /   \
         *           8     9
         *
         * Connected Component 3
         *
         *          10 ----- 11
         *
         * Connected Component 4
         *
         *              12
         *        (Isolated Vertex)
         */

        ConnectedComponentsUsingDFS5 graph = new ConnectedComponentsUsingDFS5(13);

        // Connected Component 1
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(1, 4);
        graph.addEdge(2, 5);
        graph.addEdge(2, 6);
        graph.addEdge(4, 5);

        // Connected Component 2
        graph.addEdge(7, 8);
        graph.addEdge(7, 9);

        // Connected Component 3
        graph.addEdge(10, 11);

        // Connected Component 4
        // Vertex 12 is an isolated vertex

        System.out.println("Connected Components Using DFS:");

        int count = graph.connectedComponents();

        System.out.println("Total Connected Components: " + count);
    }
}