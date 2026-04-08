package org.example;
public class Excursion extends Tour {
    public Excursion(String name, String route, double price, int duration) {
        super(name, route, price, duration);
    }

    @Override
    public String getType() {
        return "Excursion";
    }
}