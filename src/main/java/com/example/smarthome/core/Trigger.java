package com.example.smarthome.core;

public class Trigger {
    private final String key;
    private final String operator;
    private final double threshold;
    private final Runnable action;
    private final String description;

    public Trigger(String key, String operator, double threshold, Runnable action, String description) {
        this.key = key;
        this.operator = operator;
        this.threshold = threshold;
        this.action = action;
        this.description = description;
    }

    public boolean matches(String k, double value) {
        if (!this.key.equalsIgnoreCase(k)) return false;
        switch (operator) {
            case ">": return value > threshold;
            case "<": return value < threshold;
            case "==": return value == threshold;
            default: return false;
        }
    }

    public Runnable getAction() { return action; }

    @Override
    public String toString() {
        return "Trigger{" + key + " " + operator + " " + threshold + ", desc='" + description + "'}";
    }
}
