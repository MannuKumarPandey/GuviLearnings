package Day30;

import java.util.*;

public class DFSUsingExternalStack2 {

    private int vertices;
    private List<List<Integer>> graph;

    public DFSUsingExternalStack2(int vertices) {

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

    // Iterative DFS using external Stack
    public void dfs(int start) {

        boolean[] visited = new boolean[vertices];

        Stack<Integer> stack = new Stack<>();
        stack.push(start);

        while (!stack.isEmpty()) {

            int current = stack.pop();

            System.out.print(current + " ");
            visited[current] = true;



            for (int neighbour : graph.get(current)) {

                if (!visited[neighbour]) {

                    visited[neighbour] = true;
                    stack.push(neighbour);
                }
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

        DFSUsingExternalStack2 graph = new DFSUsingExternalStack2(7);

        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(1, 4);
        graph.addEdge(2, 5);
        graph.addEdge(2, 6);
        graph.addEdge(4, 5);

        System.out.println("Iterative DFS Traversal:");

        graph.dfs(0);
    }
}