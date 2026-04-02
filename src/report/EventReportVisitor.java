package report;

import device.Device;
import event.Event;
import house.Floor;
import house.House;
import house.Room;
import resident.Pet;
import resident.Resident;
import sensor.Sensor;
import sportEquipment.SportEquipment;

import java.util.ArrayList;
import java.util.List;

public class EventReportVisitor implements ReportVisitor{
    private List<Event> allEvents = new ArrayList<>();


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
        allEvents.addAll(sensor.getEventsGenerated());
    }

    @Override
    public void visitDevice(Device device) {
        allEvents.addAll(device.getEventsGenerated());
    }

    @Override
    public void visitSportEquipment(SportEquipment sportEquipment) {

    }

    @Override
    public void visitResident(Resident resident) {

    }

    @Override
    public void visitPet(Pet pet) {
        allEvents.addAll(pet.getGeneratedEvents());
    }

    public List<Event> getEvents() {
        return allEvents;
    }
}
