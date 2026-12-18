package ru.al_training.base_1.b_SyntaxInJava;

public class Part1_2_4_StringBuilder {
    public static void main(String[] args) {
        StringBuilder stringBuilder = new StringBuilder();
        String[] logs = {"ERROR: Login failed", "WARN: Slow network", "ERROR: 500 Internal Server Error", "INFO: Test finished", "ERROR: Button not found"};
        for (String log : logs) {
            if (log.startsWith("ERROR")) {
                stringBuilder
                        .append(log)
                        .append("\n");
            }
        }
        System.out.println(stringBuilder.toString());
    }
}
