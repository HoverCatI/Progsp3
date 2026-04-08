package org.example;
public interface Bookable {
    void bookTour(int index, int seats);   // бронирование тура
    void cancelBooking(int index);         // отмена брони
}