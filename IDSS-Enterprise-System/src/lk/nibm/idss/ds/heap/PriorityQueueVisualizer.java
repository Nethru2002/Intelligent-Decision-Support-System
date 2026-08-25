package lk.nibm.idss.ds.heap;

import java.util.PriorityQueue;

public class PriorityQueueVisualizer {
    private PriorityQueue<Integer> pQueue;

    public PriorityQueueVisualizer() {
        this.pQueue = new PriorityQueue<>();
    }

    public void insertElement(int val) {
        pQueue.add(val);
    }

    public int removeTop() {
        return pQueue.poll();
    }

    public int peekTop() {
        return pQueue.peek();
    }

    public boolean isEmpty() {
        return pQueue.isEmpty();
    }
}