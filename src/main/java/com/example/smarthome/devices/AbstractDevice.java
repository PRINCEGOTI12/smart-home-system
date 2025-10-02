package com.example.smarthome.devices;

import com.example.smarthome.core.SmartHomeHub;

public abstract class AbstractDevice implements Device {
    protected final int id;
    protected final String type;

    public AbstractDevice(int id, String type) {
        this.id = id;
        this.type = type;
    }

    public int getId() { return id; }
    public String getType() { return type; }

    public void update(String message) {
        // default behaviour: log notification
        System.out.println("Device[" + id + "] received update: " + message);
    }
}
