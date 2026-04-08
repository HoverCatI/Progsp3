package org.example;
public class Cruise extends Tour {
    public Cruise(String name, String route, double price, int duration) {
        super(name, route, price, duration);
    }

    @Override
    public String getType() {
        return "Cruise";
    }
}