package device.devices;

import device.Device;
import device.DeviceState;
import device.DeviceType;
import event.Event;
import event.EventSubject;
import event.EventType;
import house.House;
import observer.Observer;
import resident.Resident;
import sensor.Sensor;
import sensor.SensorType;

import java.util.List;

public class AirConditioner extends Device {

    private transient boolean eventRecieved = false;

    public AirConditioner() {
        super(DeviceType.AIR_CONDITIONER);
    }

    @Override
    public void generateEvent() {
        if(!eventRecieved){
            turnOff();
        }
        if (getDeviceState() == DeviceState.BROKEN) {
            Event deviceBrokenEvent = new Event(EventType.DEVICE_BROKEN, this, getTargets());
            System.out.println("NEW EVENT AC BROKEN");
            notifyObservers(deviceBrokenEvent);
            eventsGenerated.add(deviceBrokenEvent);
        }
        eventRecieved = false;
    }

    @Override
    public void use(Resident resident) {

    }


    @Override
    public void update(Event event) {
        if (getDeviceState() != DeviceState.BROKEN) {
            switch (event.getEventType()) {
                case EventType.HOT:
                    turnOn();
                    eventRecieved = true;
                    event.addHandler(this);
                    break;
                case EventType.COLD:
                    turnOn();
                    eventRecieved = true;
                    event.addHandler(this);
                    break;
                default:
            }
        }
    }

    @Override
    public void addAsObserver(House house){
        //přídá klimatizaci jako observera ke všem senzorum teploty
        List<Sensor> sensors = house.getAllSensorsOfType(SensorType.HEAT_SENSOR);
        for(Sensor sensor : sensors){
            sensor.addObserver(this);
        }
    }
}
