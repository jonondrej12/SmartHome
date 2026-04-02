package event;

import java.util.ArrayList;
import java.util.List;

public class Event {

    private EventType eventType;
    private EventSubject source;
    private List<EventSubject> targets = new ArrayList<>();
    private List<EventSubject> handledBy = new ArrayList<>();

    public Event(EventType eventType, EventSubject source, List<EventSubject> targets) {
        this.eventType = eventType;
        this.source = source;
        this.targets =  targets;
    }

    public EventType getEventType() {
        return eventType;
    }

    public EventSubject getSource() {
        return source;
    }

    public List<EventSubject> getTargets() {
        return targets;
    }

    public void addHandler(EventSubject eventSubject){
        handledBy.add(eventSubject);
    }

    public List<EventSubject> getHandledBy() {
        return handledBy;
    }
}
