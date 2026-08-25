package lk.nibm.idss.algorithms.graphpath;

import java.util.Arrays;

public class DijkstraShortestPath {
    public static int[] compute(int[][] graph, int src) {
        int count = graph.length;
        int[] minDist = new int[count];
        boolean[] visited = new boolean[count];

        Arrays.fill(minDist, Integer.MAX_VALUE);
        minDist[src] = 0;

        for (int i = 0; i < count - 1; i++) {
            int u = minDistance(minDist, visited, count);
            visited[u] = true;
            for (int v = 0; v < count; v++) {
                if (!visited[v] && graph[u][v] != 0 && minDist[u] != Integer.MAX_VALUE && minDist[u] + graph[u][v] < minDist[v]) {
                    minDist[v] = minDist[u] + graph[u][v];
                }
            }
        }
        return minDist;
    }

    private static int minDistance(int[] minDist, boolean[] visited, int count) {
        int min = Integer.MAX_VALUE, minIndex = -1;
        for (int v = 0; v < count; v++) {
            if (!visited[v] && minDist[v] <= min) {
                min = minDist[v];
                minIndex = v;
            }
        }
        return minIndex;
    }
}