package lk.nibm.idss.modules.task4;

import lk.nibm.idss.algorithms.search.BinarySearchEngine;
import lk.nibm.idss.algorithms.sorting.MergeSortEngine;

public class IntelligentDecisionModule {
    public void executeDecisionDiagnostic() {
        int[] decisionDataset = {45, 12, 78, 34, 89, 23};
        MergeSortEngine.sort(decisionDataset, 0, decisionDataset.length - 1);
        int targetIndex = BinarySearchEngine.search(decisionDataset, 34);
        System.out.println("Intelligent Decision search index found at: " + targetIndex);
    }
}