package house.iterator;

import house.Floor;
import house.House;
import house.Room;
import sensor.Sensor;

import java.util.List;

public class SensorIterator {
    private House house;
    private List<Floor> floors;

    private int floorIndex = 0;
    private int roomIndex = 0;
    private int sensorIndex = 0;

    public SensorIterator(House house) {
        this.house = house;
        floors = house.getFloors();
    }

    public boolean hasNext(){
        int f = floorIndex;
        int r = roomIndex;
        int s = sensorIndex;

        while (f < floors.size()) {
            Floor floor = floors.get(f);

            while (r < floor.getRooms().size()) {
                Room room = floor.getRooms().get(r);

                //kontrola aktuálního indexu senzorů
                if (s < room.getSensors().size()) {
                    return true;
                } else {
                    //jinak přesun indexu na první zařízení v další místnosti
                    s = 0;
                    r++;
                }
            }
            //po průchodu všech místností v daném patře to samé v dalším
            r = 0;
            f++;
        }

        return false;
    }


    public Sensor next(){
        Floor floor = floors.get(floorIndex);
        Room room = floor.getRooms().get(roomIndex);
        Sensor sensor = room.getSensors().get(sensorIndex);

        sensorIndex++;
        // posuneme se na další místnost/patro, pokud jsme na konci
        while (floorIndex < floors.size()) {
            floor = floors.get(floorIndex);
            room = floor.getRooms().get(roomIndex);
            if (sensorIndex >= room.getSensors().size()) {
                sensorIndex = 0;
                roomIndex++;
                if (roomIndex >= floor.getRooms().size()) {
                    roomIndex = 0;
                    floorIndex++;
                }
            } else {
                break;
            }
        }
        return sensor;
    }

}
