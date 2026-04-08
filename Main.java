package org.example;
import java.util.Scanner;

public class Main {
    private static final String ADMIN_PASS = "1234";

    public static void main(String[] args) {
        TravelAgency agency = new TravelAgency();
        agency.loadFromFile();
        Scanner sc = new Scanner(System.in);
        boolean running = true;


        while (running) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Excursion");
            System.out.println("2. Add Cruise");
            System.out.println("3. Add Expedition");
            System.out.println("4. View all tours");
            System.out.println("5. Search by name");
            System.out.println("6. Search by route");
            System.out.println("7. Filter by type");
            System.out.println("8. Filter by price (max)");
            System.out.println("9. Filter by duration (max days)");
            System.out.println("10. Combined filter (type + price + duration)");
            System.out.println("11. Sort by name");
            System.out.println("12. Sort by price");
            System.out.println("13. Statistics");
            System.out.println("14. Book tour (user)");
            System.out.println("15. Rate tour (user)");
            System.out.println("16. Admin menu (delete/edit/export)");
            System.out.println("17. Save & Exit");
            System.out.print("Choice: ");

            int choice = getIntInput(sc);
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Name: "); String n1 = sc.nextLine();
                    System.out.print("Route: "); String r1 = sc.nextLine();
                    System.out.print("Price: "); double p1 = getDoubleInput(sc);
                    System.out.print("Duration (days): "); int d1 = getIntInput(sc);
                    agency.addExcursion(n1, r1, p1, d1);
                    break;
                case 2:
                    System.out.print("Name: "); String n2 = sc.nextLine();
                    System.out.print("Route: "); String r2 = sc.nextLine();
                    System.out.print("Price: "); double p2 = getDoubleInput(sc);
                    System.out.print("Duration: "); int d2 = getIntInput(sc);
                    agency.addCruise(n2, r2, p2, d2);
                    break;
                case 3:
                    System.out.print("Name: "); String n3 = sc.nextLine();
                    System.out.print("Route: "); String r3 = sc.nextLine();
                    System.out.print("Price: "); double p3 = getDoubleInput(sc);
                    System.out.print("Duration: "); int d3 = getIntInput(sc);
                    agency.addExpedition(n3, r3, p3, d3);
                    break;
                case 4:
                    agency.viewAllTours();
                    break;
                case 5:
                    System.out.print("Search by name: "); String sn = sc.nextLine();
                    agency.searchByName(sn);
                    break;
                case 6:
                    System.out.print("Search by route: "); String sr = sc.nextLine();
                    agency.searchByRoute(sr);
                    break;
                case 7:
                    System.out.print("Type (Excursion/Cruise/Expedition): "); String tp = sc.nextLine();
                    agency.filterByType(tp);
                    break;
                case 8:
                    System.out.print("Max price: "); double mp = getDoubleInput(sc);
                    agency.filterByPrice(mp);
                    break;
                case 9:
                    System.out.print("Max days: "); int md = getIntInput(sc);
                    agency.filterByDuration(md);
                    break;
                case 10:
                    System.out.print("Type: "); String ct = sc.nextLine();
                    System.out.print("Max price: "); double cp = getDoubleInput(sc);
                    System.out.print("Max days: "); int cd = getIntInput(sc);
                    agency.combinedFilter(ct, cp, cd);
                    break;
                case 11:
                    agency.sortByName();
                    System.out.println("Sorted by name.");
                    break;
                case 12:
                    agency.sortByPrice();
                    System.out.println("Sorted by price.");
                    break;
                case 13:
                    agency.showStatistics();
                    break;
                case 14:
                    agency.viewAllTours();
                    System.out.print("Tour number: "); int bookIdx = getIntInput(sc) - 1;
                    System.out.print("Number of seats: "); int seats = getIntInput(sc);
                    agency.bookTour(bookIdx, seats);
                    break;
                case 15:
                    agency.viewAllTours();
                    System.out.print("Tour number: "); int rateIdx = getIntInput(sc) - 1;
                    System.out.print("Rating (0-5): "); double rating = getDoubleInput(sc);
                    agency.rateTour(rateIdx, rating);
                    break;
                case 16:
                    System.out.print("Admin password: "); String pass = sc.nextLine();
                    if (!pass.equals(ADMIN_PASS)) {
                        System.out.println("Wrong password.");
                        break;
                    }
                    System.out.println("--- Admin Menu ---");
                    System.out.println("A. Delete tour");
                    System.out.println("B. Edit tour (route/price)");
                    System.out.println("C. Export to CSV");
                    System.out.println("D. Import from CSV");
                    System.out.print("Choice: ");
                    String adminChoice = sc.nextLine().toUpperCase();
                    switch (adminChoice) {
                        case "A":
                            agency.viewAllTours();
                            System.out.print("Number to delete: "); int delIdx = getIntInput(sc) - 1;
                            agency.deleteTour(delIdx, ADMIN_PASS);
                            break;
                        case "B":
                            agency.viewAllTours();
                            System.out.print("Number to edit: "); int editIdx = getIntInput(sc) - 1;
                            sc.nextLine();
                            System.out.print("New route (enter to keep): "); String newRoute = sc.nextLine();
                            System.out.print("New price (0 to keep): "); double newPrice = getDoubleInput(sc);
                            agency.editTour(editIdx, newRoute, newPrice, ADMIN_PASS);
                            break;
                        case "C":
                            agency.exportToCSV();
                            break;
                        case "D":
                            agency.importFromCSV();
                            break;
                        default:
                            System.out.println("Invalid admin option.");
                    }
                    break;
                case 17:
                    agency.saveToFile();
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }

    private static int getIntInput(Scanner sc) {
        while (true) {
            try {
                return sc.nextInt();
            } catch (Exception e) {
                System.out.print("Invalid number. Enter again: ");
                sc.nextLine();
            }
        }
    }

    private static double getDoubleInput(Scanner sc) {
        while (true) {
            try {
                return sc.nextDouble();
            } catch (Exception e) {
                System.out.print("Invalid number. Enter again: ");
                sc.nextLine();
            }
        }
    }
}