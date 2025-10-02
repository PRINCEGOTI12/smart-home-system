package com.example.smarthome.devices;

public class Light extends AbstractDevice {
    private boolean on = false;

    public Light(int id) { super(id, "Light"); }

    public void turnOn() {
        if (!on) {
            on = true;
            System.out.println("Light " + id + " turned ON");
        }
    }

    public void turnOff() {
        if (on) {
            on = false;
            System.out.println("Light " + id + " turned OFF");
        }
    }

    @Override
    public String status() {
        return "Light " + id + " is " + (on ? "ON" : "OFF");
    }
}
