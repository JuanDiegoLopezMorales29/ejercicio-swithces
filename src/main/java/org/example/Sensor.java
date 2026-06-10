package org.example;

public class Sensor {

    private Monitorable device;

    public Sensor(Monitorable device) {
        this.device = device;
    }

    public void monitor() {
        System.out.println(device.getStatus());
    }
}