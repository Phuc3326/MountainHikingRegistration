package Source.feature;

import java.util.ArrayList;

import Source.model.MountainList;
import Source.model.Registration;
import Source.service.Display;
import Source.service.Search;
import Source.util.Announce;

public class StatisticsReg {
    public static void statisticsReg(ArrayList<Registration> registrations) {
        boolean found = false;
        Display.displayHeaderStatistics();

        // Calculate the numbers of participants and total cost
        for (MountainList mountain : MountainList.mountainList) {
            int numbersOfReg = 0;
            int totalCost = 0;
            for (Registration reg : registrations) {
                if (Search.search(reg, "mountain", mountain.getMountainCode())) {
                    numbersOfReg++;
                    totalCost += Integer.parseInt(reg.getTuition());
                }
            }

            // Display table
            if (numbersOfReg != 0) {
                Display.displayStatistics(mountain, Integer.toString(numbersOfReg), Integer.toString(totalCost));
                found = true;
            }
        }
        if (!found) System.out.println(Announce.noRegistration);
    }
}