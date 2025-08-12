package Source.feature;

import java.util.ArrayList;
import java.util.Scanner;

import Source.model.Registration;
import Source.service.CheckRegistrationList;
import Source.service.Display;
import Source.service.Search;
import Source.util.Announce;
import Source.service.CheckValid;

public class CampusReg {
    public static void campusReg(ArrayList<Registration> registrations, Scanner scanner) {
        if (CheckRegistrationList.isEmpty(registrations)) return;
        System.out.println("Enter the campus you want to filter: ");
        String enter = scanner.nextLine().trim();
        if (enter.length() != 2) {
            System.out.println(Announce.campusNotExist);
            return;
        }
        if (!CheckValid.campus(enter)) {
            System.out.println(Announce.campusNotExist);
            return;
        }
        boolean found = false;
        for (Registration reg : registrations) {
            if (Search.searchPart(reg, "id", enter)) {
                if (!found) Display.displayHeader();
                Display.displayInfo(reg);

                found = true;
            }
        }
        if (!found) System.out.println("There is no one regist this campus");
    }
}
