package sensor.sensors;

import event.Event;
import event.EventType;
import sensor.Sensor;
import sensor.SensorType;

public class IntruderSensor extends Sensor {

    public IntruderSensor() {
        super(SensorType.INTRUDER_SENSOR);
    }

    public void generateEvent(){
        double random = Math.random();
        if (random < 0.001){
            Event intruderEvent = new Event(EventType.INTRUDER, this, getTargets());
            System.out.println("NEW EVENT INTRUDER");
            notifyObservers(intruderEvent);
            eventsGenerated.add(intruderEvent);
        }
    }

}
