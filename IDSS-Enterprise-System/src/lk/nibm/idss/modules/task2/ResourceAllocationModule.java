package lk.nibm.idss.modules.task2;

import lk.nibm.idss.algorithms.graphpath.KnapsackDynamicProgramming;

public class ResourceAllocationModule {
    public void executeAllocationDiagnostic() {
        int[] values = {60, 100, 120};
        int[] weights = {10, 20, 30};
        int capacity = 50;
        int maxProfit = KnapsackDynamicProgramming.computeMaxProfit(capacity, weights, values, values.length);
        System.out.println("Resource Allocation Optimal Profit: " + maxProfit);
    }
}