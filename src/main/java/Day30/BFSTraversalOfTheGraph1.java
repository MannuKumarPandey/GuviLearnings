package Day30;

import java.util.*;

public class BFSTraversalOfTheGraph1 {

    private int vertices;
    private List<List<Integer>> graph;

    public BFSTraversalOfTheGraph1(int vertices) {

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

    // Breadth First Search
    public void bfs(int start) {
        boolean[] visited = new boolean[vertices];//1
        Queue<Integer> queue = new LinkedList<>();//2
        queue.offer(start);

        while (!queue.isEmpty()) {

            int current = queue.poll();

            System.out.print(current + " ");
            visited[current] = true;


            for (int neighbour : graph.get(current)) {

                if (!visited[neighbour]) {

                    visited[neighbour] = true;
                    queue.offer(neighbour);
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

        BFSTraversalOfTheGraph1 graph = new BFSTraversalOfTheGraph1(7);

        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(1, 4);
        graph.addEdge(2, 5);
        graph.addEdge(2, 6);
        graph.addEdge(4, 5);

        System.out.println("BFS Traversal:");

        graph.bfs(0);
    }
}