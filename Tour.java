package org.example;
import java.io.Serializable;

public abstract class Tour implements Serializable {
    private String name;
    private String route;
    private double price;
    private int duration;
    private int bookings;      // количество бронирований
    private double rating;     // рейтинг (0-5)

    public Tour(String name, String route, double price, int duration) {
        this.name = name;
        this.route = route;
        this.price = price;
        this.duration = duration;
        this.bookings = 0;
        this.rating = 0.0;
    }

    // Геттеры и сеттеры
    public String getName() { return name; }
    public String getRoute() { return route; }
    public double getPrice() { return price; }
    public int getDuration() { return duration; }
    public int getBookings() { return bookings; }
    public double getRating() { return rating; }

    public void setName(String name) { this.name = name; }
    public void setRoute(String route) { this.route = route; }
    public void setPrice(double price) { this.price = price; }
    public void setDuration(int duration) { this.duration = duration; }
    public void setBookings(int bookings) { this.bookings = bookings; }
    public void setRating(double rating) { this.rating = rating; }

    // Абстрактный метод для получения типа тура
    public abstract String getType();

    // Переопределяем для вывода в списке
    @Override
    public String toString() {
        return String.format("%s | %s | %.2f | %d days | %s | bookings:%d | rating:%.1f",
                name, route, price, duration, getType(), bookings, rating);
    }
}