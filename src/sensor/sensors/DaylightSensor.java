package sensor.sensors;

import event.Event;
import event.EventType;
import sensor.Sensor;
import sensor.SensorType;

public class DaylightSensor extends Sensor {
    private transient boolean isDay = true;
    private transient int hour = 0;

    public DaylightSensor() {
        super(SensorType.LIGHT_SENSOR);
    }

    public void generateEvent(){
        if (hour % 24 >= 6 && hour % 24 <= 20 && !isDay){
            isDay = true;
            Event dayEvent = new Event(EventType.DAY, this, getTargets());
            System.out.println("NEW EVENT DAY");
            notifyObservers(dayEvent);
            eventsGenerated.add(dayEvent);
        } else if((hour % 24 < 6 || hour % 24 > 20) && isDay){
            isDay = false;
            Event nightEvent = new Event(EventType.NIGHT, this, getTargets());
            System.out.println("NEW EVENT NIGHT");
            notifyObservers(nightEvent);
            eventsGenerated.add(nightEvent);
        }
        hour++;
    }
}
