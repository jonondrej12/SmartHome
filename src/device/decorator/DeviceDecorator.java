package device.decorator;

import device.Device;
import device.DeviceState;
import device.DeviceType;
import event.Event;
import event.EventSubject;
import observer.Observer;
import resident.Resident;

import java.util.List;

public abstract class DeviceDecorator extends Device{

    protected Device wrappedDevice;

    public DeviceDecorator(Device device) {
        super(device.getDeviceType());
        this.wrappedDevice = device;
    }

    @Override
    public void generateEvent(){
        wrappedDevice.generateEvent();
    }

    @Override
    public void decreaseDurablity(){
        wrappedDevice.decreaseDurablity();
    }

    @Override
    public double getDurability(){
        return wrappedDevice.getDurability();
    }

    @Override
    public DeviceType getDeviceType() {
        return wrappedDevice.getDeviceType();
    }

    @Override
    public DeviceState getDeviceState() {
        return wrappedDevice.getDeviceState();
    }


    @Override
    public void addObserver(Observer observer){
        wrappedDevice.addObserver(observer);
    }

    @Override
    public void removeObserver(Observer observer){
        wrappedDevice.removeObserver(observer);
    }

    @Override
    public List<Observer> getObservers(){
        return wrappedDevice.getObservers();
    }

    @Override
    public void notifyObservers(Event event){
        wrappedDevice.notifyObservers(event);
    }

    @Override
    public List<EventSubject> getTargets(){
        return wrappedDevice.getTargets();
    }

    @Override
    public void update(Event event) {
        wrappedDevice.update(event);
    }

    @Override
    public void use(Resident resident) {
        wrappedDevice.use(resident);
    }

    @Override
    public boolean isSomeoneUsing() {
        return wrappedDevice.isSomeoneUsing();
    }

    @Override
    public void setSomeoneUsing(boolean using) {
        wrappedDevice.setSomeoneUsing(using);
    }

    @Override
    public void turnOn(){
        wrappedDevice.turnOn();
    }

    @Override
    public void turnOff(){
        wrappedDevice.turnOff();
    }

    @Override
    public List<Event> getEventsGenerated(){
        return wrappedDevice.getEventsGenerated();
    }

    @Override
    public int getTotalRepairCosts() {
        return wrappedDevice.getTotalRepairCosts();
    }
}
