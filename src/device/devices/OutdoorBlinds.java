package device.devices;

import device.Device;
import device.DeviceState;
import device.DeviceType;
import event.Event;
import event.EventType;
import house.House;
import resident.Resident;
import sensor.Sensor;
import sensor.SensorType;

import java.util.List;

public class OutdoorBlinds extends Device {
    private transient double blindsClosedPercentage = 0;

    public OutdoorBlinds() {
        super(DeviceType.OUTDOOR_BLINDS);
    }

    @Override
    public void generateEvent() {
        if (getDeviceState() == DeviceState.BROKEN) {
            Event deviceBrokenEvent = new Event(EventType.DEVICE_BROKEN, this, getTargets());
            System.out.println("NEW EVENT OUTDOOR BLINDS BROKEN");
            notifyObservers(deviceBrokenEvent);
            eventsGenerated.add(deviceBrokenEvent);
        }
    }

    @Override
    public void use(Resident resident) {

    }

    @Override
    public void update(Event event) {
        if(getDeviceState() != DeviceState.BROKEN) {
            switch (event.getEventType()) {
                case SUNNY:
                    closeBlinds();
                    event.addHandler(this);
                    break;
                case WINDY:
                    raiseBlinds();
                    event.addHandler(this);
                    break;
                case RAINY:
                    setBlindsToHalfWay();
                    event.addHandler(this);
            }
        }
    }

    private void closeBlinds(){
        if(blindsClosedPercentage < 1){
            turnOn();
            blindsClosedPercentage = 1;
            System.out.println("closing blinds");
        }
    }

    private void raiseBlinds(){
        if(blindsClosedPercentage > 0){
            turnOn();
            blindsClosedPercentage = 0;
            System.out.println("raising blinds");
        }
    }

    private void setBlindsToHalfWay(){
        if(blindsClosedPercentage != 0.5){
            turnOn();
            blindsClosedPercentage = 0.5;
            System.out.println("setting blinds to halfway");
        }
    }

    @Override
    public void addAsObserver(House house){
        //přídá venkovni zaluzie jako observera ke všem senzorum počasí
        List<Sensor> sensors = house.getAllSensorsOfType(SensorType.WEATHER_SENSOR);
        for(Sensor sensor : sensors){
            sensor.addObserver(this);
        }
    }

}
