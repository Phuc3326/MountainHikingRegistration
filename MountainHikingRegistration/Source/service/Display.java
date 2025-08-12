package Source.service;

import Source.model.MountainList;
import Source.model.Registration;

// Display table
public class Display {
    public static void displayHeader() {
        for (int i = 1; i <= 65; i++) {
            System.out.print('-');
        }
        System.out.print('\n');

        System.out.printf("%-13s|%-13s|%-13s|%-13s|%-13s%n",
    "Student ID", "Name", "Phone", "Mountain", "Fee");

        for (int i = 1; i <= 65; i++) {
            System.out.print('-');
        }
        System.out.print('\n');
    }

    public static void displayInfo(Registration registration) {
        System.out.printf("%-13s|%-13s|%-13s|%-13s|%-13s%n",
        registration.getId().toUpperCase(),
        registration.getName().toUpperCase(),
        registration.getPhone(),
        registration.getMountain().toUpperCase(),
        registration.getTuition());
    }

    public static void displayHeaderStatistics() {
        for (int i = 1; i <= 63; i++) {
            System.out.print('-');
        }
        System.out.print('\n');

        System.out.printf("%-21s|%-21s|%-21s%n",
    "Peak Name", "Number of Participants", "Total Cost");

        for (int i = 1; i <= 63; i++) {
            System.out.print('-');
        }
        System.out.print('\n');
    }
    public static void displayStatistics(MountainList mountain, String numbers, String cost) {
        System.out.printf("%-21s|%-21s|%-21s%n",
        mountain.getMountainName() + " (" + mountain.getMountainCode() + ")",
        numbers,
        cost);
    }
}
