package sensor.sensors;

import event.Event;
import event.EventType;
import sensor.Sensor;
import sensor.SensorType;

public class WeatherSensor extends Sensor {

    private transient int hour = 0;

    public WeatherSensor() {
        super(SensorType.WEATHER_SENSOR);
    }

    @Override
    public void generateEvent() {
        double randomNum = Math.random();
        if(randomNum < 0.08){
            Event windEvent = new Event(EventType.WINDY, this, getTargets());
            System.out.println("NEW EVENT WINDY");
            notifyObservers(windEvent);
            eventsGenerated.add(windEvent);
        } else if(randomNum < 0.16){
            Event rainyEvent = new Event(EventType.RAINY, this, getTargets());
            System.out.println("NEW EVENT RAINY");
            notifyObservers(rainyEvent);
            eventsGenerated.add(rainyEvent);
        }
        else if(randomNum < 0.35 && isDay()){
            Event sunnyEvent = new Event(EventType.SUNNY, this, getTargets());
            System.out.println("NEW EVENT SUNNY");
            notifyObservers(sunnyEvent);
            eventsGenerated.add(sunnyEvent);
        }
        hour++;
    }

    private boolean isDay() {
        return hour % 24 >= 6 && hour % 24 <= 20;
    }
}
