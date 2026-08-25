package lk.nibm.idss.ds.queue;

import java.util.LinkedList;
import java.util.Queue;

public class ArrayQueue {
    private Queue<Integer> queueEngine = new LinkedList<>();

    public void enqueue(int val) {
        queueEngine.add(val);
    }

    public int dequeue() {
        return queueEngine.remove();
    }

    public int peek() {
        return queueEngine.peek();
    }

    public boolean isEmpty() {
        return queueEngine.isEmpty();
    }
}