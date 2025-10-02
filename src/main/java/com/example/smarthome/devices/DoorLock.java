package com.example.smarthome.devices;

public class DoorLock extends AbstractDevice {
    private boolean locked = true;

    public DoorLock(int id) { super(id, "DoorLock"); }

    public void lock() {
        if (!locked) {
            locked = true;
            System.out.println("Door " + id + " locked");
        }
    }

    public void unlock() {
        if (locked) {
            locked = false;
            System.out.println("Door " + id + " unlocked");
        }
    }

    @Override
    public String status() {
        return "Door " + id + " is " + (locked ? "Locked" : "Unlocked");
    }
}
