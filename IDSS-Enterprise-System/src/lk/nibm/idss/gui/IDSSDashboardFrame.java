package lk.nibm.idss.gui;

import lk.nibm.idss.exception.ExceptionHandlerRegistry;
import lk.nibm.idss.modules.task1.RouteOptimizationModule;
import lk.nibm.idss.modules.task2.ResourceAllocationModule;
import lk.nibm.idss.modules.task3.NetworkAnalysisModule;
import lk.nibm.idss.modules.task4.IntelligentDecisionModule;
import lk.nibm.idss.modules.task5.AdvancedOptimizationModule;
import lk.nibm.idss.threading.WorkerThreadPool;

import java.awt.*;
import java.awt.event.*;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class IDSSDashboardFrame extends Frame implements ActionListener {
    private TextArea consoleLogArea;
    private Button executeButton;

    public IDSSDashboardFrame() {
        setTitle("IDSS Enterprise Dashboard & Console");
        setLayout(null);
        setSize(700, 500);

        consoleLogArea = new TextArea();
        consoleLogArea.setBounds(30, 50, 635, 330);
        consoleLogArea.setEditable(false);

        executeButton = new Button("Run Full System Diagnostics");
        executeButton.setBounds(250, 410, 200, 40);
        executeButton.addActionListener(this);

        add(consoleLogArea);
        add(executeButton);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        redirectSystemStreams();
        setLocationRelativeTo(null);
        setVisible(true);
        
        System.out.println("IDSS Dashboard Initialized. Ready to execute pipeline...");
    }

    private void redirectSystemStreams() {
        OutputStream out = new OutputStream() {
            @Override
            public void write(int b) {
                consoleLogArea.append(String.valueOf((char) b));
            }

            @Override
            public void write(byte[] b, int off, int len) {
                consoleLogArea.append(new String(b, off, len));
            }
        };
        PrintStream printStream = new PrintStream(out, true);
        System.setOut(printStream);
        System.setErr(printStream);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        executeButton.setEnabled(false);
        consoleLogArea.setText("");
        
        new Thread(() -> {
            try {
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
            } catch (Exception ex) {
                ex.printStackTrace();
            } finally {
                executeButton.setEnabled(true);
            }
        }).start();
    }

    public static void main(String[] args) {
        new IDSSDashboardFrame();
    }
}