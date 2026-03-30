package utils;

import java.util.*;

public class Logger {

    private static List<String> logs = new ArrayList<>();

    public static void log(String msg) {
        logs.add(msg);
    }

    public static void viewLogs() {
        for (String l : logs) {
            System.out.println(l);
        }
    }
}