package Day29;

import java.util.ArrayList;
import java.util.List;

public class DirectedGraphAdjacencyList {

    int vertices;
    List<List<Integer>> adjacencyList;

    // Constructor
    DirectedGraphAdjacencyList(int vertices) {

        this.vertices = vertices;

        adjacencyList = new ArrayList<>();

        // Create an empty list for every vertex
        for (int i = 0; i < vertices; i++) {

            adjacencyList.add(new ArrayList<>());
        }
    }

    // Add a directed edge
    void addEdge(int source, int destination) {

        adjacencyList.get(source).add(destination);
    }

    // Remove a directed edge
    void removeEdge(int source, int destination) {

        adjacencyList.get(source)
                .remove(Integer.valueOf(destination));
    }

    // Check whether an edge exists
    boolean hasEdge(int source, int destination) {

        return adjacencyList.get(source)
                .contains(destination);
    }

    // Get all outgoing neighbours
    List<Integer> getNeighbours(int vertex) {

        return adjacencyList.get(vertex);
    }

    // Display adjacency list
    void displayGraph() {

        for (int i = 0; i < vertices; i++) {

            System.out.print(i + " -> ");

            for (int neighbour : adjacencyList.get(i)) {

                System.out.print(neighbour + " ");
            }

            System.out.println();
        }
    }

    // Main method
    public static void main(String[] args) {

        DirectedGraphAdjacencyList graph = new DirectedGraphAdjacencyList(4);

        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(0, 3);
        graph.addEdge(1, 3);
        graph.addEdge(2, 3);

        graph.displayGraph();
    }
}