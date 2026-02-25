package model;

public class SmartLight extends Device implements Switchable, Configurable {

    private int brightness; // 0 - 100

    public SmartLight(String id, String name) {
        super(id, name);
        this.brightness = 0;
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

    public int getBrightness() {
        return brightness;
    }
}
