package org.example;

public class CoffeeMachine implements Switchable {

    @Override
    public void turnOn() {
        System.out.println("Cafetera inteligente encendida");
    }

    @Override
    public void turnOff() {
        System.out.println("Cafetera inteligente apagada");
    }
}