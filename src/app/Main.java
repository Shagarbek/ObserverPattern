package app;

import concrete.*;

public class Main {
    public static void main(String[] args) {
        Menu menu = new Menu();
        Customer customer1 = new Customer("Nur");
        Customer customer2 = new Customer("Apathy");
        Waiter waiter1 = new Waiter("waiter1");

        menu.attach(customer1);
        menu.attach(customer2);
        menu.attach(waiter1);

        menu.addDish("Burger");
        menu.addDish("Doner");

        menu.setMessage("New menu dish: Sushi");
        menu.detach(customer2);
        menu.setMessage("Price update: Sushi costs 2500 tenge");

        System.out.println(menu.getMessage());
    }
}
