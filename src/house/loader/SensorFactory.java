package house.loader;

import sensor.Sensor;
import sensor.sensors.DaylightSensor;
import sensor.sensors.HeatSensor;
import sensor.sensors.IntruderSensor;
import sensor.sensors.WeatherSensor;

public class SensorFactory {

    public static Sensor createSensor(String type) {
        switch(type) {
            case "HEAT_SENSOR": return new HeatSensor();
            case "LIGHT_SENSOR": return new DaylightSensor();
            case "WEATHER_SENSOR": return new WeatherSensor();
            case "INTRUDER_SENSOR": return new IntruderSensor();
            default: throw new IllegalArgumentException("Unknown sensor type: " + type);
        }
    }
}
