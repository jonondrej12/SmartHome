package resident;

import event.Event;
import event.EventSubject;
import event.EventType;
import house.House;
import house.other.PetBowl;
import observer.Observer;
import observer.Publisher;
import report.ReportVisitor;
import report.Visitable;

import java.util.ArrayList;
import java.util.List;

public abstract class Pet implements Observer, Publisher, EventSubject, Visitable {

    private String name;
    private int age;
    private final int hoursTillHungry;
    private transient boolean busy = false;
    private transient int hoursWithoutFood = 0;
    private transient boolean hungry = false;
    protected transient House house;
    private PetBowl petBowl;
    private transient List<Observer> observers = new ArrayList<>();
    private PetType petType;
    protected transient List<Event> generatedEvents = new ArrayList<>();

    public Pet(String name, int age, int hoursTillHungry, PetBowl petBowl, PetType petType) {
        this.name = name;
        this.age = age;
        this.hoursTillHungry = hoursTillHungry;
        this.petBowl = petBowl;
        this.petType = petType;
    }

    public boolean isHungry() {
        return hungry;
    }

    public String getName() {
        return name;
    }

    public List<EventSubject> getTargets(){
        List<Observer> observers = getObservers();
        List<EventSubject> targets = observers.stream()
                .map(o -> (EventSubject) o)
                .toList();
        return targets;
    }

    public void setHungry(boolean hungry) {
        this.hungry = hungry;
    }

    public boolean isBusy() {
        return busy;
    }

    public void setBusy(boolean busy) {
        this.busy = busy;
    }

    public int getHoursTillHungry() {
        return hoursTillHungry;
    }

    public int getHoursWithoutFood() {
        return hoursWithoutFood;
    }

    public PetBowl getPetBowl() {
        return petBowl;
    }

    public int getAge() {
        return age;
    }

    public PetType getPetType() {
        return petType;
    }

    private void goEat(){
        boolean ate = petBowl.eatFood(this);
        if(!ate){
            Event bowlEmptyEvent = new Event(EventType.PET_BOWL_EMPTY, this, getTargets());
            System.out.println("NEW EVENT PET_BOWL_EMPTY");
            notifyObservers(bowlEmptyEvent);
            generatedEvents.add(bowlEmptyEvent);
        }
    }

    public void increaseHoursWithoutFood() {
        this.hoursWithoutFood = hoursWithoutFood+1;
    }

    protected abstract void spendFreeTime();

    public void simulatePet() {
        if(isHungry()){
            goEat();
        }
        else{
            increaseHoursWithoutFood();
        }
        if(!isBusy()){
            spendFreeTime();
        }
        if(getHoursWithoutFood() >= getHoursTillHungry()){
            setHungry(true);
        }
    }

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

    public void goForAWalk(){
        setBusy(true);
    }

    public void resetPet(){
        setBusy(false);
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visitPet(this);
    }

    public List<Event> getGeneratedEvents() {
        return generatedEvents;
    }

    public abstract void addAsObserver();

    public void setHouse(House house) {
        this.house = house;
    }
}
