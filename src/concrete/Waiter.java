package concrete;

import app.Observer;

public class Waiter implements Observer {
    private String name;

    public Waiter(String name) {
        this.name = name;
    }

    @Override
    public void update(String message) {
        System.out.println("Waiter " + name + " received notification: " + message);
    }
}
