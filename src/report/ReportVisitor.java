package report;

import device.Device;
import house.Floor;
import house.House;
import house.Room;
import resident.Pet;
import resident.Resident;
import sensor.Sensor;
import sportEquipment.SportEquipment;

public interface ReportVisitor {

    void visitHouse(House house);
    void visitFloor(Floor floor);
    void visitRoom(Room room);
    void visitSensor(Sensor sensor);
    void visitDevice(Device device);
    void visitSportEquipment(SportEquipment sportEquipment);
    void visitResident(Resident resident);
    void visitPet(Pet pet);

}
