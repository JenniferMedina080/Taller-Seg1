package model;

public abstract class Device {

    protected String id;
    protected String name;
    protected boolean status;

    public Device(String id, String name) {
        this.id = id;
        this.name = name;
        this.status = false;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Name: " + name +
                " | Status: " + (status ? "ON" : "OFF");
    }
}
