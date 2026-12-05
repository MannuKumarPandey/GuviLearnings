package Day29;

public class UndirectedGraphAdjacencyMatrix {

    int vertices;
    int[][] adjacencyMatrix;

    // Constructor
    UndirectedGraphAdjacencyMatrix(int vertices) {

        this.vertices = vertices;

        adjacencyMatrix = new int[vertices][vertices];
    }

    // Add an edge
    void addEdge(int source, int destination) {

        adjacencyMatrix[source][destination] = 1;

        adjacencyMatrix[destination][source] = 1;
    }

    // Remove an edge
    void removeEdge(int source, int destination) {

        adjacencyMatrix[source][destination] = 0;

        adjacencyMatrix[destination][source] = 0;
    }

    // Check whether an edge exists
    boolean hasEdge(int source, int destination) {

        return adjacencyMatrix[source][destination] == 1;
    }

    // Display the adjacency matrix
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

        UndirectedGraphAdjacencyMatrix graph = new UndirectedGraphAdjacencyMatrix(4);

        graph.addEdge(0, 1);// 0-> 1 && 1 -> 0
        graph.addEdge(0, 2);// 0->2 && 2-> 0
        graph.addEdge(0, 3);//0-> 3 && 3-> 0
        graph.addEdge(1, 3);//1-> 3 & 3-> 1
        graph.addEdge(2, 3);//2-> 3 && 3-> 2

        graph.displayGraph();
    }
}
