package org.example;

public class AirConditioner implements Switchable, Monitorable {

    @Override
    public void turnOn() {
        System.out.println("Aire acondicionado encendido");
    }

    @Override
    public void turnOff() {
        System.out.println("Aire acondicionado apagado");
    }

    @Override
    public String getStatus() {
        return "Aire acondicionado - temperatura ambiente: 22°C";
    }
}