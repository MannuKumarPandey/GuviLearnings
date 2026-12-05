package Day29;


public class DirectedGraphAdjacencyMatrix {

    int vertices;
    int[][] adjacencyMatrix;

    // Constructor
    DirectedGraphAdjacencyMatrix(int vertices) {

        this.vertices = vertices;

        adjacencyMatrix = new int[vertices][vertices];
    }

    // Add a directed edge
    void addEdge(int source, int destination) {

        adjacencyMatrix[source][destination] = 1;
    }

    // Remove a directed edge
    void removeEdge(int source, int destination) {

        adjacencyMatrix[source][destination] = 0;
    }

    // Check whether an edge exists
    boolean hasEdge(int source, int destination) {

        return adjacencyMatrix[source][destination] == 1;
    }

    // Display all outgoing neighbours
    void displayNeighbours(int vertex) {

        for (int i = 0; i < vertices; i++) {

            if (adjacencyMatrix[vertex][i] == 1) {

                System.out.print(i + " ");
            }
        }

        System.out.println();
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

        DirectedGraphAdjacencyMatrix graph = new DirectedGraphAdjacencyMatrix(4);

        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(0, 3);
        graph.addEdge(1, 3);
        graph.addEdge(2, 3);

        graph.displayGraph();
    }
}