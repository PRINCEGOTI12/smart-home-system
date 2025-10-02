package com.example.smarthome.devices;

public interface Device {
    int getId();
    String getType();
    String status();
    void update(String message); // observer update
}
