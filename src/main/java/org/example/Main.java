package org.example;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== Control mediante interruptores ===");

        LightBulb bulb = new LightBulb();
        Switch bulbSwitch = new Switch(bulb);
        bulbSwitch.operate();
        bulbSwitch.turnOff();

        Fan fan = new Fan();
        Switch fanSwitch = new Switch(fan);
        fanSwitch.operate();
        fanSwitch.turnOff();

        CoffeeMachine coffeeMachine = new CoffeeMachine();
        Switch coffeeSwitch = new Switch(coffeeMachine);
        coffeeSwitch.operate();
        coffeeSwitch.turnOff();

        SmartFridge fridge = new SmartFridge();
        Switch fridgeSwitch = new Switch(fridge);
        fridgeSwitch.operate();
        fridgeSwitch.turnOff();

        AirConditioner airConditioner = new AirConditioner();
        Switch airSwitch = new Switch(airConditioner);
        airSwitch.operate();
        airSwitch.turnOff();

        MonitoringServer server = new MonitoringServer();
        Switch serverSwitch = new Switch(server);
        serverSwitch.operate();
        serverSwitch.turnOff();

        System.out.println();
        System.out.println("=== Monitoreo de dispositivos compatibles ===");

        Sensor fridgeSensor = new Sensor(fridge);
        fridgeSensor.monitor();

        Sensor airSensor = new Sensor(airConditioner);
        airSensor.monitor();

        Sensor serverSensor = new Sensor(server);
        serverSensor.monitor();


    }
}