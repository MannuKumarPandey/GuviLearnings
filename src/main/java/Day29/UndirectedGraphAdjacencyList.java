package Day29;

import java.util.ArrayList;
import java.util.List;

public class UndirectedGraphAdjacencyList {

    int vertices;
    List<List<Integer>> adjacencyList;

    // Constructor
    UndirectedGraphAdjacencyList(int vertices) {

        this.vertices = vertices;

        adjacencyList = new ArrayList<>();//vertices is not used here

        // Create an empty list for every vertex
        for (int i = 0; i < vertices; i++) {

            adjacencyList.add(new ArrayList<>());
        }
    }

    // Add an edge
    void addEdge(int source, int destination) {

        adjacencyList.get(source).add(destination);

        adjacencyList.get(destination).add(source);
    }

    // Remove an edge
    void removeEdge(int source, int destination) {

        adjacencyList.get(source)
                .remove(Integer.valueOf(destination));

        adjacencyList.get(destination)
                .remove(Integer.valueOf(source));
    }

    // Check whether an edge exists
    boolean hasEdge(int source, int destination) {

        return adjacencyList.get(source)
                .contains(destination);
    }

    // Get all neighbours of a vertex
    List<Integer> getNeighbours(int vertex) {

        return adjacencyList.get(vertex);
    }

    // Display the adjacency list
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

        UndirectedGraphAdjacencyList graph = new UndirectedGraphAdjacencyList(4);

        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(0, 3);
        graph.addEdge(1, 3);
        graph.addEdge(2, 3);

        graph.displayGraph();
    }
}