package Day29;


public class WightedUndirectedAdjMatrixGraph {

    int vertices;
    int[][] adjacencyMatrix;

    // Constructor
    WightedUndirectedAdjMatrixGraph(int vertices) {

        this.vertices = vertices;

        adjacencyMatrix = new int[vertices][vertices];
    }

    // Add an edge
    void addEdge(int source, int destination, int weight) {

        // Unweighted Directed Graph
        // adjacencyMatrix[source][destination] = 1;

        // Unweighted Undirected Graph
        // adjacencyMatrix[source][destination] = 1;
        // adjacencyMatrix[destination][source] = 1;

        // Weighted Directed Graph
        // adjacencyMatrix[source][destination] = weight;

        // Weighted Undirected Graph
        adjacencyMatrix[source][destination] = weight;

        adjacencyMatrix[destination][source] = weight;
    }

    // Remove an edge
    void removeEdge(int source, int destination) {

        // Directed Graph
        // adjacencyMatrix[source][destination] = 0;

        // Undirected Graph
        adjacencyMatrix[source][destination] = 0;

        adjacencyMatrix[destination][source] = 0;
    }

    // Check whether an edge exists
    boolean hasEdge(int source, int destination) {

        // Unweighted Graph
        // return adjacencyMatrix[source][destination] == 1;

        // Weighted Graph (0 represents no edge)
        return adjacencyMatrix[source][destination] != 0;
    }

    // Get the weight of an edge
    int getWeight(int source, int destination) {

        return adjacencyMatrix[source][destination];
    }

    // Update the weight of an existing edge
    void updateWeight(int source, int destination, int weight) {

        if (hasEdge(source, destination)) {

            adjacencyMatrix[source][destination] = weight;

            adjacencyMatrix[destination][source] = weight;
        }
    }

    // Display all neighbours with their weights
    void displayNeighbours(int vertex) {

        for (int i = 0; i < vertices; i++) {

            if (adjacencyMatrix[vertex][i] != 0) {

                System.out.println(
                        "Neighbour: " + i +
                                ", Weight: " + adjacencyMatrix[vertex][i]
                );
            }
        }
    }

    // Display adjacency matrix
    void displayGraph() {

        for (int i = 0; i < vertices; i++) {

            for (int j = 0; j < vertices; j++) {

                System.out.print(adjacencyMatrix[i][j] + " ");
            }

            System.out.println();
        }
    }

    // Main method
    public static void main(String[] args) {

        WightedUndirectedAdjMatrixGraph graph = new WightedUndirectedAdjMatrixGraph(4);

        graph.addEdge(0, 1, 10);
        graph.addEdge(0, 2, 20);
        graph.addEdge(0, 3, 30);
        graph.addEdge(1, 3, 40);
        graph.addEdge(2, 3, 50);

        graph.displayGraph();
    }
}