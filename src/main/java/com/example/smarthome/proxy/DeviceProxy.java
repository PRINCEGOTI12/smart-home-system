package com.example.smarthome.proxy;

import com.example.smarthome.devices.*;
import com.example.smarthome.core.SmartHomeHub;

public class DeviceProxy implements Device {
    private final Device real;
    private SmartHomeHub hubRef = null;

    public DeviceProxy(Device real) {
        this.real = real;
        // if thermostat, allow hub registration later to set reference
    }

    @Override
    public int getId() { return real.getId(); }

    @Override
    public String getType() { return real.getType(); }

    @Override
    public String status() { return real.status(); }

    @Override
    public void update(String message) {
        // check access policy (simple example), then forward
        System.out.println("Proxy[" + real.getId() + "]: forwarding update -> " + message);
        real.update(message);
    }

    // Domain-specific convenience methods with access control
    public void turnOn() {
        if (real instanceof Light) {
            System.out.println("Proxy: request turnOn for Light " + real.getId());
            ((Light) real).turnOn();
        } else {
            System.out.println("Proxy: turnOn not supported for " + real.getType());
        }
    }

    public void turnOff() {
        if (real instanceof Light) {
            System.out.println("Proxy: request turnOff for Light " + real.getId());
            ((Light) real).turnOff();
        }
    }

    public void setTemperature(double t) {
        if (real instanceof Thermostat) {
            System.out.println("Proxy: request setTemperature for Thermostat " + real.getId());
            Thermostat th = (Thermostat) real;
            th.setTemperature(t);
        }
    }

    public void lock() {
        if (real instanceof DoorLock) {
            System.out.println("Proxy: request lock for Door " + real.getId());
            ((DoorLock) real).lock();
        }
    }

    public void unlock() {
        if (real instanceof DoorLock) {
            System.out.println("Proxy: request unlock for Door " + real.getId());
            ((DoorLock) real).unlock();
        }
    }

    // Expose underlying device for advanced wiring (careful in real apps)
    public Device getUnderlying() { return real; }
}
