package com.example.smarthome;

import com.example.smarthome.core.*;
import com.example.smarthome.devices.*;
import com.example.smarthome.factory.*;
import com.example.smarthome.proxy.*;

import java.time.LocalTime;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Starting Smart Home System demo...\n");

        SmartHomeHub hub = new SmartHomeHub();
        DeviceFactory factory = new ConcreteDeviceFactory();

        // Create devices via Factory Method
        Device light1 = factory.createDevice(1, DeviceType.LIGHT);
        Device thermostat = factory.createDevice(2, DeviceType.THERMOSTAT);
        Device door = factory.createDevice(3, DeviceType.DOOR_LOCK);

        // Wrap devices with proxy for controlled access/logging
        DeviceProxy pLight = new DeviceProxy(light1);
        DeviceProxy pThermo = new DeviceProxy(thermostat);
        DeviceProxy pDoor = new DeviceProxy(door);

        // Register proxies to hub (observers)
        hub.register(pLight);
        hub.register(pThermo);
        hub.register(pDoor);

        // Initialize thermostat temperature (uses specialized method)
        if (pThermo instanceof ThermostatProxy) {
            // no-op, but demonstrates possibility
        }

        // Direct control through proxy
        pLight.turnOn();
        pThermo.setTemperature(70);
        pDoor.lock();

        // Add a schedule: turn on light at specific time (uses simple scheduling with delay)
        hub.scheduleTask(LocalTime.now().plusSeconds(5), () -> pLight.turnOff(), "Turn off light after 5s");

        // Add a trigger: when temperature > 75 -> turn off light
        hub.addTrigger(new Trigger("temperature", ">", 75, () -> pLight.turnOff(), "Auto-turn-off light if hot"));

        // Simulate temperature change that will fire triggers
        System.out.println("\n-- Simulating thermostat temp changes --");
        pThermo.setTemperature(76); // should trigger action to turn off light

        // Give scheduler time to run scheduled tasks
        Thread.sleep(8000);

        System.out.println("\nFinal Status Report:\n" + hub.statusReport());

        // Clean up
        hub.shutdown();
        System.out.println("Demo finished.");
    }
}
