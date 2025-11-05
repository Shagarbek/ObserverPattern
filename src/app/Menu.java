package app;

import java.util.ArrayList;
import java.util.List;

public class Menu implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private List<String> dishes = new ArrayList<>();
    private String message;

    public void setMessage(String message) {
        this.message = message;
        notifyObservers();
    }

    public String getMessage() {
        return message;
    }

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

















//    @Override
//    public void notifyObservers() {
//    List<String> reversedDishes = new ArrayList<>(dishes);
//        java.util.Collections.reverse(reversedDishes);
//        for (Observer observer : observers) {
//            observer.update(message);
//        }
//    }

