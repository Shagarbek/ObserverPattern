package concrete;

import app.Observer;

public class Waiter implements Observer {
    private String id;

    public Waiter(String id) {
        this.id = id;
    }

    @Override
    public String update(String message) {
        System.out.println("Waiter " + id + " got update: " + message);
        return message;
    }
}