package lk.nibm.idss.modules.task3;

import lk.nibm.idss.algorithms.graphpath.PrimsMinimumSpanningTree;

public class NetworkAnalysisModule {
    public void executeNetworkDiagnostic() {
        int[][] mstGraph = {
            {0, 2, 0, 6, 0},
            {2, 0, 3, 8, 5},
            {0, 3, 0, 0, 7},
            {6, 8, 0, 0, 9},
            {0, 5, 7, 9, 0}
        };
        int mstWeight = PrimsMinimumSpanningTree.computeMST(mstGraph, 5);
        System.out.println("Network Analysis MST Weight: " + mstWeight);
    }
}