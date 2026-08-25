package lk.nibm.idss.algorithms.graphpath;

public class EuclideanGCDEngine {
    public static int computeGCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}