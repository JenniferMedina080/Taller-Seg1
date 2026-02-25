package model;

public class SmartThermostat extends Device implements Switchable, Configurable {

    private double temperature; // 16 - 30

    public SmartThermostat(String id, String name) {
        super(id, name);
        this.temperature = 20;
    }

    @Override
    public void turnOn() {
        status = true;
    }

    @Override
    public void turnOff() {
        status = false;
    }

    @Override
    public boolean isOn() {
        return status;
    }

    @Override
    public void configure(double value) throws InvalidValueException {
        //implementar
    }

    public double getTemperature() {
        return temperature;
    }
}
