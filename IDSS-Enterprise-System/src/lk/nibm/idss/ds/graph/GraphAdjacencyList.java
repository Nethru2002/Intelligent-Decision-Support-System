package lk.nibm.idss.ds.graph;

import java.util.LinkedList;

public class GraphAdjacencyList {
    private LinkedList<Integer>[] adjListArray;

    @SuppressWarnings("unchecked")
    public GraphAdjacencyList(int vertices) {
        adjListArray = new LinkedList[vertices];
        for (int i = 0; i < vertices; i++) {
            adjListArray[i] = new LinkedList<>();
        }
    }

    public void addEdge(int src, int dest) {
        adjListArray[src].add(dest);
        adjListArray[dest].add(src); // For undirected graphs
    }

    public LinkedList<Integer> getNeighbors(int vertex) {
        return adjListArray[vertex];
    }
}