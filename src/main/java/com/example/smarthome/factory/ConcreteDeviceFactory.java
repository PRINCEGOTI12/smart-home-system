package com.example.smarthome.factory;

import com.example.smarthome.devices.*;
import com.example.smarthome.core.SmartHomeHub;

public class ConcreteDeviceFactory extends DeviceFactory {
    @Override
    public Device createDevice(int id, DeviceType type) {
        switch (type) {
            case LIGHT: return new Light(id);
            case THERMOSTAT: 
                Thermostat t = new Thermostat(id);
                return t;
            case DOOR_LOCK: return new DoorLock(id);
            default: throw new IllegalArgumentException("Unknown device type: " + type);
        }
    }
}
