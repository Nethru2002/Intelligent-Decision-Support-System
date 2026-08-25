package lk.nibm.idss.threading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ConcurrentTaskMonitor {
    private ExecutorService executorService;

    public ConcurrentTaskMonitor(int poolSize) {
        this.executorService = Executors.newFixedThreadPool(poolSize);
    }

    public void submitTask(Runnable task) {
        executorService.submit(task);
    }

    public void shutdownMonitor() {
        executorService.shutdown();
    }
}