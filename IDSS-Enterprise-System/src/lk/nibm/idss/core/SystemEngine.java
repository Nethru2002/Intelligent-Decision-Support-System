package lk.nibm.idss.core;

import lk.nibm.idss.exception.ExceptionHandlerRegistry;
import lk.nibm.idss.modules.task1.RouteOptimizationModule;
import lk.nibm.idss.modules.task2.ResourceAllocationModule;
import lk.nibm.idss.modules.task3.NetworkAnalysisModule;
import lk.nibm.idss.modules.task4.IntelligentDecisionModule;
import lk.nibm.idss.modules.task5.AdvancedOptimizationModule;
import lk.nibm.idss.threading.WorkerThreadPool;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class SystemEngine {
    public static void initializeSystemPipeline() throws InterruptedException {
        System.out.println("=== Starting Intelligent Decision Support System (IDSS) Pipeline ===");
        
        ExceptionHandlerRegistry.executeGuardedRoutines();

        BlockingQueue<Integer> sharedBlockingQueue = new ArrayBlockingQueue<>(10);
        WorkerThreadPool worker1 = new WorkerThreadPool("Worker-Alpha", sharedBlockingQueue);
        Thread t1 = new Thread(worker1);
        t1.start();

        sharedBlockingQueue.put(100);
        sharedBlockingQueue.put(200);

        new RouteOptimizationModule().executeRoutingDiagnostic();
        new ResourceAllocationModule().executeAllocationDiagnostic();
        new NetworkAnalysisModule().executeNetworkDiagnostic();
        new IntelligentDecisionModule().executeDecisionDiagnostic();
        new AdvancedOptimizationModule().executeOptimizationDiagnostic();

        t1.join();
        System.out.println("=== IDSS Enterprise System Pipeline Terminated Successfully ===");
    }
}