package lk.nibm.idss.threading;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

public class WorkerThreadPool implements Runnable {
    private String workerName;
    private BlockingQueue<Integer> sharedQueue;

    public WorkerThreadPool(String name, BlockingQueue<Integer> queue) {
        this.workerName = name;
        this.sharedQueue = queue;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Integer taskData = sharedQueue.poll(2, TimeUnit.SECONDS);
                if (taskData == null) {
                    break;
                }
                System.out.println("Worker " + workerName + " processed payload: " + taskData);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Worker " + workerName + " shut down successfully.");
    }
}