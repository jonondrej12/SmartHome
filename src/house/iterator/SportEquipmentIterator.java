package house.iterator;

import house.Floor;
import house.House;
import house.Room;
import sportEquipment.SportEquipment;

import java.util.List;
import java.util.NoSuchElementException;

public class SportEquipmentIterator {
    private House house;
    private List<Floor> floors;

    private int floorIndex = 0;
    private int roomIndex = 0;
    private int sportEquipmentIndex = 0;

    public SportEquipmentIterator(House house) {
        this.house = house;
        floors = house.getFloors();
    }

    public boolean hasNext(){
        int f = floorIndex;
        int r = roomIndex;
        int s = sportEquipmentIndex;

        while (f < floors.size()) {
            Floor floor = floors.get(f);

            while (r < floor.getRooms().size()) {
                Room room = floor.getRooms().get(r);

                //kontrola aktuálního indexu vybavení
                if (s < room.getSportEquipment().size()) {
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


    public SportEquipment next(){
        while (floorIndex < floors.size()) {
            Floor floor = floors.get(floorIndex);
            Room room = floor.getRooms().get(roomIndex);

            if (sportEquipmentIndex < room.getSportEquipment().size()) {
                SportEquipment current = room.getSportEquipment().get(sportEquipmentIndex);
                sportEquipmentIndex++;

                // posun indexů, pokud jsme na konci místnosti
                if (sportEquipmentIndex >= room.getSportEquipment().size()) {
                    sportEquipmentIndex = 0;
                    roomIndex++;
                    if (roomIndex >= floor.getRooms().size()) {
                        roomIndex = 0;
                        floorIndex++;
                    }
                }
                return current;
            } else {
                // prázdná místnost přeskočit
                sportEquipmentIndex = 0;
                roomIndex++;
                if (roomIndex >= floor.getRooms().size()) {
                    roomIndex = 0;
                    floorIndex++;
                }
            }
        }
        throw new NoSuchElementException();
    }
}
