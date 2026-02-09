package com.example.simplecalculator;

import java.util.ArrayList;
import java.util.List;

public class Calculator {

    private final List<String> tokens = new ArrayList<>();
    private boolean advancedMode = false;
    private final StringBuilder history = new StringBuilder();

    public void push(String value) {
        tokens.add(value);
    }

    public int calculate() {
        if (tokens.isEmpty()) return 0;

        int result = Integer.parseInt(tokens.get(0));

        for (int i = 1; i < tokens.size() - 1; i += 2) {
            String op = tokens.get(i);
            int next = Integer.parseInt(tokens.get(i + 1));

            switch (op) {
                case "+": result += next; break;
                case "-": result -= next; break;
                case "*": result *= next; break;
                case "/":
                    if (next != 0) result /= next;
                    break;
            }
        }
        return result;
    }

    public void clear() {
        tokens.clear();
    }

    public String getExpression() {
        StringBuilder sb = new StringBuilder();
        for (String t : tokens) sb.append(t);
        return sb.toString();
    }

    public void toggleMode() {
        advancedMode = !advancedMode;
    }

    public boolean isAdvancedMode() {
        return advancedMode;
    }

    public void addHistory(String line) {
        if (!advancedMode) return;
        if (history.length() > 0) history.append("\n");
        history.append(line);
    }

    public String getHistory() {
        return history.toString();
    }
}
