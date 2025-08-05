// utils/ExceptionHandler.java
package utils;

public class ExceptionHandler {

    public static void handleException(String message, Exception e) {
        System.err.println("[EXCEPTION] " + message + ": " + e.getMessage());
        e.printStackTrace();
    }
}
