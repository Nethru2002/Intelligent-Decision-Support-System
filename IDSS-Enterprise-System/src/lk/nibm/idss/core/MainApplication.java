package lk.nibm.idss.core;

public class MainApplication {
    public static void main(String[] args) {
        try {
            SystemEngine.initializeSystemPipeline();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}