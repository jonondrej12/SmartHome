package sensor;

import event.Event;
import event.EventSubject;
import observer.Observer;
import observer.Publisher;
import report.ReportVisitor;
import report.Visitable;

import java.util.ArrayList;
import java.util.List;

public abstract class Sensor implements Publisher, EventSubject, Visitable {
    private transient  List<Observer> observers = new ArrayList<>();
    private SensorType sensorType;
    protected transient List<Event> eventsGenerated = new ArrayList<>();

    public Sensor(SensorType sensorType) {
        this.sensorType = sensorType;
    }

    // Metodu budou implementovat potomci
    public abstract void generateEvent();

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    public void notifyObservers(Event event) {
        for (Observer observer : observers) {
            observer.update(event);
        }
    }

    public List<Observer> getObservers(){
        return observers;
    }

    public List<EventSubject> getTargets(){
        List<Observer> observers = getObservers();
        List<EventSubject> targets = observers.stream()
                .map(o -> (EventSubject) o)
                .toList();
        return targets;
    }

    public SensorType getSensorType() {
        return sensorType;
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visitSensor(this);
    }

    public List<Event> getEventsGenerated() {
        return eventsGenerated;
    }
}
