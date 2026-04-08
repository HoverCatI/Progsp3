package org.example;
public class Expedition extends Tour {
    public Expedition(String name, String route, double price, int duration) {
        super(name, route, price, duration);
    }

    @Override
    public String getType() {
        return "Expedition";
    }
}