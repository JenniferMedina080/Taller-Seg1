package model;

public class SecurityCamera extends Device implements Switchable {

    private boolean recording;

    public SecurityCamera(String id, String name) {
        super(id, name);
        this.recording = false;
    }

    @Override
    public void turnOn() {
       //implementar
    }

    @Override
    public void turnOff() {
        //implementar
    }

    @Override
    public boolean isOn() {
        //implementar
    }

    public void startRecording() {
      //implementar
    }

    public void stopRecording() {
        recording = false;
    }

    public boolean isRecording() {
        return recording;
    }
}
