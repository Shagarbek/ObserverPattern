package app;

import java.util.ArrayList;
import java.util.List;

public class Menu implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private List<String> dishes = new ArrayList<>();

    public void addDish(String dish) {
        dishes.add(dish);
        notifyObservers();
    }

    public void removeDish(String dish) {
        dishes.remove(dish);
        notifyObservers();
    }

    @Override
    public void attach(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        String message = "Menu updated: " + dishes;
        for (Observer observer : observers) {
            observer.update(message);
        }
    }
}
