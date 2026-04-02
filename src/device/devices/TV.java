package device.devices;

import device.Device;
import device.DeviceState;
import device.DeviceType;
import event.Event;
import event.EventType;
import house.House;
import resident.Resident;


public class TV extends Device {

    public TV() {
        super(DeviceType.TV);
    }

    @Override
    public void generateEvent() {
        if (getDeviceState() == DeviceState.BROKEN) {
            Event deviceBrokenEvent = new Event(EventType.DEVICE_BROKEN, this, getTargets());
            System.out.println("NEW EVENT TV BROKEN");
            notifyObservers(deviceBrokenEvent);
            eventsGenerated.add(deviceBrokenEvent);
        }
    }

    @Override
    public void update(Event event) {

    }

    @Override
    public void use(Resident resident) {
        if (getDeviceState() != DeviceState.BROKEN) {
            someoneUsing = true;
            turnOn();
            resident.setUsedDevice(this);

            System.out.println(resident.getName() + " is watching TV");
        }
    }

    @Override
    public void addAsObserver(House house){    }
}
