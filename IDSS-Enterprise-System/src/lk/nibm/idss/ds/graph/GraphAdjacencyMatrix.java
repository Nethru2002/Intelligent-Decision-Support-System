package lk.nibm.idss.ds.graph;

public class GraphAdjacencyMatrix {
    private int[][] adjMatrix;
    private int vertexCount;

    public GraphAdjacencyMatrix(int vertices) {
        this.vertexCount = vertices;
        this.adjMatrix = new int[vertices][vertices];
    }

    public void addEdge(int i, int j, int weight) {
        if (i >= 0 && i < vertexCount && j >= 0 && j < vertexCount) {
            adjMatrix[i][j] = weight;
            adjMatrix[j][i] = weight;
        }
    }

    public int[][] getMatrix() {
        return adjMatrix;
    }
}