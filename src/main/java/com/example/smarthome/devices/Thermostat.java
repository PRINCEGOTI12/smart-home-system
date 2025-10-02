package com.example.smarthome.devices;

import com.example.smarthome.core.SmartHomeHub;

public class Thermostat extends AbstractDevice {
    private double temperature = 70;
    private SmartHomeHub hub; // optional back-reference to notify triggers

    public Thermostat(int id) {
        super(id, "Thermostat");
    }

    public void setHub(SmartHomeHub hub) {
        this.hub = hub;
    }

    public void setTemperature(double temp) {
        this.temperature = temp;
        System.out.println("Thermostat " + id + " set to " + temperature + "°F");
        if (hub != null) {
            hub.evaluateTriggers("temperature", temperature);
        }
    }

    public double getTemperature() { return temperature; }

    @Override
    public String status() {
        return "Thermostat " + id + " is set to " + temperature + " degrees";
    }
}
