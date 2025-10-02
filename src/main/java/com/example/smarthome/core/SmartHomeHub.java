package com.example.smarthome.core;

import com.example.smarthome.devices.Device;

import java.time.LocalTime;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

public class SmartHomeHub {
    private final List<Device> devices = new CopyOnWriteArrayList<>();
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
    private final List<Trigger> triggers = new CopyOnWriteArrayList<>();

    public void register(Device d) {
        devices.add(d);
        System.out.println("Hub: Registered device -> " + d.getId() + " (" + d.getType() + ")");
    }

    public void unregister(Device d) {
        devices.remove(d);
        System.out.println("Hub: Unregistered device -> " + d.getId());
    }

    public void notifyAllDevices(String message) {
        System.out.println("Hub: Notifying all devices -> " + message);
        for (Device d : devices) {
            d.update(message);
        }
    }

    public void scheduleTask(LocalTime time, Runnable task, String description) {
        LocalTime now = LocalTime.now();
        long delaySeconds = Duration.between(now, time).getSeconds();
        if (delaySeconds < 0) delaySeconds = 0;
        System.out.println("Hub: Scheduling task '" + description + "' to run in " + delaySeconds + "s");
        scheduler.schedule(() -> {
            System.out.println("[Scheduled] " + description);
            task.run();
            notifyAllDevices("Scheduled: " + description);
        }, delaySeconds, TimeUnit.SECONDS);
    }

    public void addTrigger(Trigger t) {
        triggers.add(t);
        System.out.println("Hub: Added trigger -> " + t);
    }

    public void evaluateTriggers(String key, double value) {
        for (Trigger t : triggers) {
            if (t.matches(key, value)) {
                System.out.println("Hub: Trigger matched -> " + t);
                t.getAction().run();
            }
        }
    }

    public String statusReport() {
        return devices.stream()
                .map(Device::status)
                .collect(Collectors.joining("\n"));
    }

    public void shutdown() {
        scheduler.shutdownNow();
        System.out.println("Hub: Scheduler shutdown");
    }
}
