package concrete;

import app.Observer;

public class Customer implements Observer {
    private String name;

    public Customer(String name) {
        this.name = name;
    }

    @Override
    public String update(String message) {
        System.out.println("Customer " + name + " received notification: " + message);
        return message;
    }
}
