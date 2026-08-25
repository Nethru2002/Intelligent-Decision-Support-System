package lk.nibm.idss.ds.queue;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class NetworkBlockingQueueManager {
    private BlockingQueue<String> blockingQueue;

    public NetworkBlockingQueueManager(int capacity) {
        this.blockingQueue = new ArrayBlockingQueue<>(capacity);
    }

    public void produceItem(String item) throws InterruptedException {
        blockingQueue.put(item);
    }

    public String consumeItem() throws InterruptedException {
        return blockingQueue.take();
    }

    public int size() {
        return blockingQueue.size();
    }
}