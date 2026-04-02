package sensor.sensors;

import event.Event;
import event.EventType;
import sensor.Sensor;
import sensor.SensorType;

import java.util.List;

public class HeatSensor extends Sensor {

    public HeatSensor() {
        super(SensorType.HEAT_SENSOR);
    }

    public void generateEvent(){
        double random = Math.random();
        if (random < 0.05){
            Event hotEvent = new Event(EventType.HOT, this, getTargets());
            System.out.println("NEW EVENT HOT");
            notifyObservers(hotEvent);
            eventsGenerated.add(hotEvent);
        } else if (random < 0.1) {
            Event coldEvent = new Event(EventType.COLD, this, getTargets());
            System.out.println("NEW EVENT COLD");
            notifyObservers(coldEvent);
            eventsGenerated.add(coldEvent);
        }
    }

}
