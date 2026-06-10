package org.example;

public class SmartFridge implements Switchable, Monitorable {

    @Override
    public void turnOn() {
        System.out.println("Nevera inteligente encendida");
    }

    @Override
    public void turnOff() {
        System.out.println("Nevera inteligente apagada");
    }

    @Override
    public String getStatus() {
        return "Nevera inteligente - temperatura interna: 4°C";
    }
}