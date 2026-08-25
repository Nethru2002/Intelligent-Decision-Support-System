package lk.nibm.idss.modules.task5;

import lk.nibm.idss.algorithms.graphpath.FordFulkersonMaxFlow;

public class AdvancedOptimizationModule {
    public void executeOptimizationDiagnostic() {
        int[][] flowGraph = {
            {0, 16, 13, 0, 0, 0},
            {0, 0, 10, 12, 0, 0},
            {0, 4, 0, 0, 14, 0},
            {0, 0, 9, 0, 0, 20},
            {0, 0, 0, 7, 0, 4},
            {0, 0, 0, 0, 0, 0}
        };
        int maxFlow = FordFulkersonMaxFlow.computeMaxFlow(flowGraph, 0, 5);
        System.out.println("Advanced Optimization Max Flow Calculated: " + maxFlow);
    }
}