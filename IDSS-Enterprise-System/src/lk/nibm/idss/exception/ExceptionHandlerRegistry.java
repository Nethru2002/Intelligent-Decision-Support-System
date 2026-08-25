package lk.nibm.idss.exception;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ExceptionHandlerRegistry {
    public static void executeGuardedRoutines() {
        try {
            @SuppressWarnings("unused")
            int val = 5 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception Caught!");
        }

        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            System.out.println("Number Format Exception Caught!");
        }

        try {
            String reference = null;
            if (reference == null) {
                throw new NullPointerException();
            }
        } catch (NullPointerException e) {
            System.out.println("Null Pointer Exception Caught!");
        }

        try {
            int[] arr = new int[5];
            arr[7] = 34;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Out of Bounds Caught!");
        }

        try {
            String text = "NIBM";
            text.charAt(10);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("String Index Out of Bounds Caught!");
        }

        File file = new File("E://non_existent_idss_file.txt");
        try (Scanner scanner = new Scanner(file)) {
        } catch (FileNotFoundException e) {
            System.out.println("File Not Found Exception Caught!");
        }
    }
}