package org.example;

public class MonitoringServer implements Switchable, Monitorable {

    @Override
    public void turnOn() {
        System.out.println("Servidor de monitoreo encendido");
    }

    @Override
    public void turnOff() {
        System.out.println("Servidor de monitoreo apagado");
    }

    @Override
    public String getStatus() {
        return "Servidor de monitoreo - uso de CPU: 68%";
    }
}