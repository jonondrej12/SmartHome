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

public class Lights extends Device {

    public Lights() {
        super(DeviceType.LIGHTS);
    }

    @Override
    public void generateEvent() {
        if (getDeviceState() == DeviceState.BROKEN) {
            Event deviceBrokenEvent = new Event(EventType.DEVICE_BROKEN, this, getTargets());
            System.out.println("NEW EVENT LIGHTS BROKEN");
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
                case DAY:
                    turnOff();
                    event.addHandler(this);
                    break;
                case NIGHT:
                    turnOn();
                    event.addHandler(this);
                    break;
                default:
            }
        }
    }

    @Override
    public void addAsObserver(House house){
        //přídá světla jako observera ke všem senzorum denniiho svetla
        List<Sensor> sensors = house.getAllSensorsOfType(SensorType.LIGHT_SENSOR);
        for(Sensor sensor : sensors){
            sensor.addObserver(this);
        }
    }


}
