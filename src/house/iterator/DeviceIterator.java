package house.iterator;

import device.Device;
import house.Floor;
import house.House;
import house.Room;

import java.util.List;

public class DeviceIterator {
    private House house;
    private List<Floor> floors;

    private int floorIndex = 0;
    private int roomIndex = 0;
    private int deviceIndex = 0;

    public DeviceIterator(House house) {
        this.house = house;
        floors = house.getFloors();
    }

    public boolean hasNext(){
            int f = floorIndex;
            int r = roomIndex;
            int d = deviceIndex;

            while (f < floors.size()) {
                Floor floor = floors.get(f);

                while (r < floor.getRooms().size()) {
                    Room room = floor.getRooms().get(r);

                    //kontrola aktuálního indexu zařízení
                    if (d < room.getDevices().size()) {
                        return true;
                    } else {
                        //jinak přesun indexu na první zařízení v další místnosti
                        d = 0;
                        r++;
                    }
                }
                //po průchodu všech místností v daném patře to samé v dalším
                r = 0;
                f++;
            }

            return false;
        }


    public Device next(){
        Floor floor = floors.get(floorIndex);
        Room room = floor.getRooms().get(roomIndex);
        Device device = room.getDevices().get(deviceIndex);

        deviceIndex++;
        // posuneme se na další místnost/patro, pokud jsme na konci
        while (floorIndex < floors.size()) {
            floor = floors.get(floorIndex);
            room = floor.getRooms().get(roomIndex);
            if (deviceIndex >= room.getDevices().size()) {
                deviceIndex = 0;
                roomIndex++;
                if (roomIndex >= floor.getRooms().size()) {
                    roomIndex = 0;
                    floorIndex++;
                }
            } else {
                break;
            }
        }

        return device;
    }

}
