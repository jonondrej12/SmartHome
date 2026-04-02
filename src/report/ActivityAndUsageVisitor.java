package report;

import device.Device;
import house.Floor;
import house.House;
import house.Room;
import resident.Pet;
import resident.Resident;
import resident.activity.Activity;
import sensor.Sensor;
import sportEquipment.SportEquipment;

public class ActivityAndUsageVisitor implements ReportVisitor{
    private StringBuilder output = new StringBuilder();

    private void insertNewRow(){
        String nl = System.lineSeparator();
        output.append(nl);
    }

    @Override
    public void visitHouse(House house) {

    }

    @Override
    public void visitFloor(Floor floor) {

    }

    @Override
    public void visitRoom(Room room) {

    }

    @Override
    public void visitSensor(Sensor sensor) {

    }

    @Override
    public void visitDevice(Device device) {

    }

    @Override
    public void visitSportEquipment(SportEquipment sportEquipment) {

    }

    @Override
    public void visitResident(Resident resident) {
        output.append("RESIDENT");
        insertNewRow();
        output.append(" resident name: " + resident.getName());
        insertNewRow();
        output.append(" resident age: " + resident.getAge());
        insertNewRow();
        output.append(" resident type: " + resident.getResidentType());
        insertNewRow();
        output.append(" resident actvities: ");
        insertNewRow();

        for(Activity activity : resident.getActivitiesPerformed()){
            output.append("  resident " + activity.getResident().getName() + " " + activity.getResident().getResidentType());
            output.append(" used ");
            if(activity.getUsedDeviceOrEquipment() instanceof Device){
                Device usedDevice = (Device) activity.getUsedDeviceOrEquipment();
                output.append("device " + usedDevice.getDeviceType());
                insertNewRow();
            } else if(activity.getUsedDeviceOrEquipment() instanceof SportEquipment){
                SportEquipment usedSportEquipment = (SportEquipment) activity.getUsedDeviceOrEquipment();
                output.append("sport equipment " + usedSportEquipment.getEquipmentType());
                insertNewRow();
            }
        }
    }

    @Override
    public void visitPet(Pet pet) {

    }

    public String getReport() {
        return output.toString();
    }
}
