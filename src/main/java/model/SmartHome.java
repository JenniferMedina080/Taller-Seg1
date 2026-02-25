package model;

import java.util.ArrayList;

public class SmartHome {

    private ArrayList<Device> devices;

    public SmartHome() {
        devices = new ArrayList<>();
    }

    public boolean addDevice(Device device) {
        //implementar
    }

    public Device findDeviceById(String id) throws DeviceNotFoundException {
        //implementar
    }

    public void turnOnDevice(String id) throws DeviceNotFoundException {
        Device d = findDeviceById(id);
        ((Switchable) d).turnOn();
    }

    public void turnOffDevice(String id) throws DeviceNotFoundException {
        Device d = findDeviceById(id);
        ((Switchable) d).turnOff();
    }

    public ArrayList<Device> getAllDevices() {
        return devices;
    }
}