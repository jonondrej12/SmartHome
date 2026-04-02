package device;

import event.Event;
import event.EventSubject;
import house.House;
import observer.Observer;
import observer.Publisher;
import report.ReportVisitor;
import report.Visitable;
import resident.Resident;
import resident.activity.Usable;

import java.util.ArrayList;
import java.util.List;

public abstract class Device implements Observer, EventSubject, Publisher, Visitable, Usable {

    private transient int totalRepairCosts = 0;
    private DeviceType deviceType;

    private transient DeviceState deviceState = DeviceState.OFF;
    private transient double durability = 100;
    private transient int canDadRepair = 0;

    protected transient List<Event> eventsGenerated = new ArrayList<>();
    transient List<Observer>  observers = new ArrayList<>();

    protected transient boolean someoneUsing = false;

    public Device(DeviceType deviceType) {
        this.deviceType = deviceType;
    }

    public abstract void generateEvent();

    public void decreaseDurablity(){
        if(deviceState != DeviceState.BROKEN) {
            double random = (Math.random() * getDurabilityDecreaseRate());
            durability = durability - random;
            if (durability <= 0) {
                deviceState = DeviceState.BROKEN;
            }
        }
    }

    protected double getDurabilityDecreaseRate(){
        return 2;
    }

    public double getDurability(){
        return durability;
    }

    public void repair() {
        durability = 100;
        deviceState = DeviceState.OFF;
    }

    public DeviceType getDeviceType() {
        return deviceType;
    }

    public DeviceState getDeviceState() {
        return deviceState;
    }


    @Override
    public void addObserver(Observer observer){
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer){
        observers.removeIf(obs -> obs.equals(observer));
    }

    @Override
    public List<Observer> getObservers(){
        return observers;
    }

    @Override
    public void notifyObservers(Event event){
        for (Observer observer : observers) {
            observer.update(event);
        }
    }

    public List<EventSubject> getTargets(){
        List<Observer> observers = getObservers();
        List<EventSubject> targets = observers.stream()
                .map(o -> (EventSubject) o)
                .toList();
        return targets;
    }

    public void turnOn(){
        if(deviceState != DeviceState.BROKEN) {
            deviceState = DeviceState.ON;
        }
    }

    public void turnOff(){
        if(deviceState != DeviceState.BROKEN) {
            deviceState = DeviceState.OFF;
        }
    }

    public int getCanDadRepair() {
        return canDadRepair;
    }

    public void setCanDadRepair(int canDadRepair) {
        this.canDadRepair = canDadRepair;
    }

    public void increaseRepairCosts(int cost){
        totalRepairCosts += cost;
    }

    public int getTotalRepairCosts() {
        return totalRepairCosts;
    }

    protected void setDeviceState(DeviceState deviceState){
        this.deviceState = deviceState;
    }

    public boolean isSomeoneUsing() {
        return someoneUsing;
    }

    public void setSomeoneUsing(boolean someoneUsing) {
        this.someoneUsing = someoneUsing;
    }

    public abstract void use(Resident resident);

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visitDevice(this);
    }

    public List<Event> getEventsGenerated() {
        return eventsGenerated;
    }

    public abstract void addAsObserver(House house);
}
