package app;

import concrete.*;

public class Main {
    public static void main(String[] args) {
        Menu menu = new Menu();
        Customer customer1 = new Customer("Nur");
        Customer customer2 = new Customer("Apathy");

        menu.attach(customer1);
        menu.attach(customer2);

        menu.addDish("Burger");
        menu.addDish("Pizza");
        menu.addDish("Doner");
    }
}
