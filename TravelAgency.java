package org.example;
import java.io.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TravelAgency implements Bookable, Rateable {
    private List<Tour> tours = new ArrayList<>();
    private final String DATA_FILE = "tours.dat";
    private final String LOG_FILE = "journal.log";
    private final String CSV_FILE = "tours_export.csv";
    private final String ADMIN_PASS = "1234";

    // Логирование
    private void logAction(String action) {
        try (FileWriter fw = new FileWriter(LOG_FILE, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            out.println(timestamp + " - " + action);
        } catch (IOException e) {
            System.err.println("Log error: " + e.getMessage());
        }
    }

    // Добавление туров
    public void addExcursion(String name, String route, double price, int duration) {
        tours.add(new Excursion(name, route, price, duration));
        logAction("Added Excursion: " + name);
    }
    public void addCruise(String name, String route, double price, int duration) {
        tours.add(new Cruise(name, route, price, duration));
        logAction("Added Cruise: " + name);
    }
    public void addExpedition(String name, String route, double price, int duration) {
        tours.add(new Expedition(name, route, price, duration));
        logAction("Added Expedition: " + name);
    }

    // Просмотр всех
    public void viewAllTours() {
        if (tours.isEmpty()) {
            System.out.println("No tours.");
            return;
        }
        for (int i = 0; i < tours.size(); i++) {
            System.out.println((i+1) + ". " + tours.get(i));
        }
    }

    // Удаление (админ)
    public void deleteTour(int index, String password) {
        if (!password.equals(ADMIN_PASS)) {
            System.out.println("Wrong password!");
            return;
        }
        if (index >= 0 && index < tours.size()) {
            String name = tours.get(index).getName();
            tours.remove(index);
            logAction("Deleted tour: " + name);
            System.out.println("Deleted.");
        } else {
            System.out.println("Invalid index.");
        }
    }

    // Редактирование маршрута/цены (админ)
    public void editTour(int index, String route, double price, String password) {
        if (!password.equals(ADMIN_PASS)) {
            System.out.println("Wrong password!");
            return;
        }
        if (index >= 0 && index < tours.size()) {
            Tour t = tours.get(index);
            if (route != null && !route.isEmpty()) t.setRoute(route);
            if (price > 0) t.setPrice(price);
            logAction("Edited tour: " + t.getName());
            System.out.println("Tour updated.");
        } else {
            System.out.println("Invalid index.");
        }
    }

    // Поиск по названию
    public void searchByName(String keyword) {
        boolean found = false;
        for (Tour t : tours) {
            if (t.getName().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(t);
                found = true;
            }
        }
        if (!found) System.out.println("Not found.");
    }

    // Поиск по маршруту
    public void searchByRoute(String keyword) {
        boolean found = false;
        for (Tour t : tours) {
            if (t.getRoute().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(t);
                found = true;
            }
        }
        if (!found) System.out.println("Not found.");
    }

    // Фильтр по типу
    public void filterByType(String type) {
        for (Tour t : tours) {
            if (t.getType().equalsIgnoreCase(type)) {
                System.out.println(t);
            }
        }
    }

    // Фильтр по цене (до)
    public void filterByPrice(double maxPrice) {
        for (Tour t : tours) {
            if (t.getPrice() <= maxPrice) {
                System.out.println(t);
            }
        }
    }

    // Фильтр по длительности (до)
    public void filterByDuration(int maxDays) {
        for (Tour t : tours) {
            if (t.getDuration() <= maxDays) {
                System.out.println(t);
            }
        }
    }

    // КОМБИНИРОВАННЫЙ ФИЛЬТР: тип ∧ цена ≤ maxPrice ∧ длительность ≤ maxDays
    public void combinedFilter(String type, double maxPrice, int maxDays) {
        for (Tour t : tours) {
            if (t.getType().equalsIgnoreCase(type) &&
                    t.getPrice() <= maxPrice &&
                    t.getDuration() <= maxDays) {
                System.out.println(t);
            }
        }
    }

    // Сортировка по названию
    public void sortByName() {
        tours.sort(Comparator.comparing(Tour::getName));
        logAction("Sorted by name");
    }

    // Сортировка по цене
    public void sortByPrice() {
        tours.sort(Comparator.comparingDouble(Tour::getPrice));
        logAction("Sorted by price");
    }

    // Статистика по типам + средняя цена + топ-3 длинных
    public void showStatistics() {
        int exc = 0, cru = 0, exp = 0;
        double totalPrice = 0;
        for (Tour t : tours) {
            if (t instanceof Excursion) exc++;
            else if (t instanceof Cruise) cru++;
            else if (t instanceof Expedition) exp++;
            totalPrice += t.getPrice();
        }
        double avgPrice = tours.isEmpty() ? 0 : totalPrice / tours.size();
        System.out.println("Excursions: " + exc + ", Cruises: " + cru + ", Expeditions: " + exp + ", Total: " + tours.size());
        System.out.printf("Average price: %.2f\n", avgPrice);

        // Топ-3 самых длительных туров
        List<Tour> sortedByDuration = new ArrayList<>(tours);
        sortedByDuration.sort((a,b) -> Integer.compare(b.getDuration(), a.getDuration()));
        System.out.println("Top-3 longest tours:");
        int limit = Math.min(3, sortedByDuration.size());
        for (int i = 0; i < limit; i++) {
            Tour t = sortedByDuration.get(i);
            System.out.println((i+1) + ". " + t.getName() + " (" + t.getDuration() + " days)");
        }
    }

    // === Реализация интерфейсов ===
    @Override
    public void bookTour(int index, int seats) {
        if (index >= 0 && index < tours.size()) {
            Tour t = tours.get(index);
            t.setBookings(t.getBookings() + seats);
            logAction("Booked " + seats + " seats for " + t.getName());
            System.out.println("Booked successfully.");
        } else {
            System.out.println("Invalid index.");
        }
    }

    @Override
    public void cancelBooking(int index) {
        if (index >= 0 && index < tours.size()) {
            Tour t = tours.get(index);
            t.setBookings(0);
            logAction("Cancelled booking for " + t.getName());
            System.out.println("Booking cancelled.");
        } else {
            System.out.println("Invalid index.");
        }
    }

    @Override
    public void rateTour(int index, double rating) {
        if (index >= 0 && index < tours.size()) {
            if (rating < 0 || rating > 5) {
                System.out.println("Rating must be 0-5.");
                return;
            }
            Tour t = tours.get(index);
            t.setRating(rating);
            logAction("Rated " + t.getName() + " with " + rating);
            System.out.println("Rating saved.");
        } else {
            System.out.println("Invalid index.");
        }
    }

    // Сохранение/загрузка бинарного файла (сериализация)
    public void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(tours);
            logAction("Saved data to " + DATA_FILE);
            System.out.println("Data saved.");
        } catch (IOException e) {
            System.out.println("Save error: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void loadFromFile() {
        File f = new File(DATA_FILE);
        if (!f.exists()) {
            System.out.println("No saved data. Starting fresh.");
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            tours = (List<Tour>) ois.readObject();
            System.out.println("Loaded " + tours.size() + " tours.");
            logAction("Loaded data from " + DATA_FILE);
        } catch (Exception e) {
            System.out.println("Load error: " + e.getMessage());
        }
    }

    // Экспорт в CSV
    public void exportToCSV() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(CSV_FILE))) {
            pw.println("Name,Route,Price,Duration,Type,Bookings,Rating");
            for (Tour t : tours) {
                pw.printf("%s,%s,%.2f,%d,%s,%d,%.1f\n",
                        t.getName(), t.getRoute(), t.getPrice(), t.getDuration(),
                        t.getType(), t.getBookings(), t.getRating());
            }
            logAction("Exported to " + CSV_FILE);
            System.out.println("Exported to " + CSV_FILE);
        } catch (IOException e) {
            System.out.println("Export error: " + e.getMessage());
        }
    }

    // Импорт из CSV (ожидается файл с заголовками, разделитель запятая)
    public void importFromCSV() {
        File f = new File(CSV_FILE);
        if (!f.exists()) {
            System.out.println("CSV file not found.");
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(CSV_FILE))) {
            String line = br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 7) continue;
                String name = parts[0];
                String route = parts[1];
                double price = Double.parseDouble(parts[2]);
                int duration = Integer.parseInt(parts[3]);
                String type = parts[4];
                int bookings = Integer.parseInt(parts[5]);
                double rating = Double.parseDouble(parts[6]);
                Tour t = null;
                if (type.equals("Excursion")) t = new Excursion(name, route, price, duration);
                else if (type.equals("Cruise")) t = new Cruise(name, route, price, duration);
                else if (type.equals("Expedition")) t = new Expedition(name, route, price, duration);
                if (t != null) {
                    t.setBookings(bookings);
                    t.setRating(rating);
                    tours.add(t);
                }
            }
            logAction("Imported from " + CSV_FILE);
            System.out.println("Imported from CSV.");
        } catch (Exception e) {
            System.out.println("Import error: " + e.getMessage());
        }
    }
}