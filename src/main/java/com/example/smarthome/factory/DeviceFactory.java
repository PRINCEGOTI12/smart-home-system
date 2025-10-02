package com.example.smarthome.factory;

import com.example.smarthome.devices.Device;

public abstract class DeviceFactory {
    public abstract Device createDevice(int id, DeviceType type);
}
