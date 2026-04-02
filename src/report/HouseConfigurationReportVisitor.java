package report;

import device.Device;
import house.Floor;
import house.House;
import house.Room;
import resident.Pet;
import resident.Resident;
import sensor.Sensor;
import sportEquipment.SportEquipment;

public class HouseConfigurationReportVisitor implements  ReportVisitor{
    private StringBuilder output = new StringBuilder();

    private void insertNewRow(){
        String nl = System.lineSeparator();
        output.append(nl);
    }

    @Override
    public void visitHouse(House house) {
        output.append("HOUSE");
        insertNewRow();
        output.append(" House adress: " + house.getAdress());
        insertNewRow();
    }

    @Override
    public void visitFloor(Floor floor) {
        output.append("  FLOOR");
        insertNewRow();
        output.append("   floor number: " + floor.getFloorNumber());
        insertNewRow();
    }

    @Override
    public void visitRoom(Room room) {
        output.append("    ROOM");
        insertNewRow();
        output.append("     room type: " + room.getRoomType());
        insertNewRow();
    }

    @Override
    public void visitSensor(Sensor sensor) {
        output.append("      SENSOR");
        insertNewRow();
        output.append("       sensor type: " + sensor.getSensorType());
        insertNewRow();
    }

    @Override
    public void visitDevice(Device device) {
        output.append("      DEVICE");
        insertNewRow();
        output.append("       device type: " + device.getDeviceType());
        insertNewRow();
    }

    @Override
    public void visitSportEquipment(SportEquipment sportEquipment) {
        output.append("      SPORT EQUIPMNET");
        insertNewRow();
        output.append("       sport equipment type: " + sportEquipment.getEquipmentType());
        insertNewRow();
    }

    @Override
    public void visitResident(Resident resident) {
        output.append("  RESIDENT");
        insertNewRow();
        output.append("   resident name: " + resident.getName());
        insertNewRow();
        output.append("   resident age: " + resident.getAge());
        insertNewRow();
        output.append("   resident type: " + resident.getResidentType());
        insertNewRow();
        output.append("   hours till hungry: " + resident.getHoursTillHungry());
        insertNewRow();
    }

    @Override
    public void visitPet(Pet pet) {
        output.append("  PET");
        insertNewRow();
        output.append("   pet name: " + pet.getName());
        insertNewRow();
        output.append("   pet age: " + pet.getAge());
        insertNewRow();
        output.append("   pet type: " + pet.getPetType());
        insertNewRow();
        output.append("   hours till hungry: " + pet.getHoursTillHungry());
        insertNewRow();
    }

    public String getReport() {
        return output.toString();
    }
}
