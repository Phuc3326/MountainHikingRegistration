package Source.main;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

import Source.feature.CampusReg;
import Source.feature.DeleteReg;
import Source.feature.DisplayReg;
import Source.feature.NewReg;
import Source.feature.SaveReg;
import Source.feature.SearchNameReg;
import Source.feature.StatisticsReg;
import Source.feature.UpdateReg;
import Source.model.MountainList;
import Source.model.Registration;
import Source.service.LoadRegistrations;

public class Main {
    public static void main(String[] args) {
        MountainList.initializeMountainList(); // initialize the mountainlist buffer from MountainList.txt file
        ArrayList<Registration> registrations = new ArrayList<>(); // create the array that contain all registrations
        LoadRegistrations.loadRegistrations(registrations); // load to the array data from registrations.dat file (if have)
        Scanner scanner = new Scanner(System.in);

        int n;
        do {
            Menu.menu();
            try {
                n = scanner.nextInt();
                scanner.nextLine();
            }
            catch (InputMismatchException e) {
                System.out.println("Your choice is not in the menu");
                scanner.nextLine();
                continue;
            }
            
            if (n == 1) NewReg.newReg(registrations, scanner);
            if (n == 2) UpdateReg.updateReg(registrations, scanner);
            if (n == 3) DisplayReg.displayReg(registrations);
            if (n == 4) DeleteReg.deleteReg(registrations, scanner);
            if (n == 5) SearchNameReg.searchNameReg(registrations, scanner);
            if (n == 6) CampusReg.campusReg(registrations, scanner);
            if (n == 7) StatisticsReg.statisticsReg(registrations);
            if (n == 8) SaveReg.saveReg(registrations);
            if (n == 9) break;
            if (n > 9 || n < 1) System.out.println("Your choice is not in the menu");
        } while (true);

        System.out.println("Do you want to save before exiting?");
        String exit = scanner.nextLine();
        if (exit.equalsIgnoreCase("Y")) SaveReg.saveReg(registrations);
        scanner.close();
    }
}