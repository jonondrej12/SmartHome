package observer;

import event.Event;

import java.util.ArrayList;
import java.util.List;

public interface Publisher {

    public void addObserver(Observer observer);

    public void removeObserver(Observer observer);

    public List<Observer> getObservers();

    public void notifyObservers(Event event);

}
