package report;

import device.Device;
import event.Event;
import event.EventSubject;
import house.House;
import resident.Pet;
import resident.Resident;
import sensor.Sensor;

import java.util.Comparator;
import java.util.List;

public class EventReportGenerator {
    private House house;
    private StringBuilder output = new StringBuilder();

    public EventReportGenerator(House house) {
        this.house = house;
    }

    private void insertNewRow(){
        String nl = System.lineSeparator();
        output.append(nl);
    }


    private List<Event> getSortedEvents(){
        EventReportVisitor reportVisitor = new EventReportVisitor();
        house.accept(reportVisitor);
        List<Event> events = reportVisitor.getEvents();
        events.sort(Comparator.comparing(Event::getEventType));
        return events;
    }

    public String getEventReport(){
        List<Event> events = getSortedEvents();

        for(Event event : events){
            output.append("EVENT");
            insertNewRow();
            output.append(" Event type: " + event.getEventType());
            insertNewRow();

            EventSubject source = event.getSource();
            output.append(" Event source: ");
            if(source instanceof Sensor){
                output.append(((Sensor) source).getSensorType());
            } else if (source instanceof Device) {
                output.append(((Device) source).getDeviceType());
            }
            else if (source instanceof Pet) {
                output.append(((Pet) source).getPetType());
            }
            insertNewRow();

            List<EventSubject> targets = event.getHandledBy();
            output.append(" Event handlers: ");
            for(EventSubject target : targets){
                if(target instanceof Resident){
                    output.append(((Resident) target).getResidentType());
                }
                else if(target instanceof Device){
                    output.append(((Device) target).getDeviceType());
                }
                else if(target instanceof Pet){
                    output.append(((Pet) target).getPetType());
                }
                output.append(", ");
            }
            insertNewRow();
        }
        return output.toString();
    }



}
