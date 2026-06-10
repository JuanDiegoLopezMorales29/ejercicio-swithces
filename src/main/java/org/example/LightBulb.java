package org.example;

public class LightBulb implements Switchable {

    @Override
    public void turnOn() {
        System.out.println("Bombilla encendida");
    }

    @Override
    public void turnOff() {
        System.out.println("Bombilla apagada");
    }
}