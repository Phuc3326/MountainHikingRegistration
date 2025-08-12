package Source.feature;

import java.util.ArrayList;
import java.util.Scanner;

import Source.model.Registration;
import Source.service.CheckRegistrationList;
import Source.service.Display;
import Source.service.Search;
import Source.util.Announce;
import Source.util.Prompt;

public class DeleteReg {
    public static void deleteReg(ArrayList<Registration> registrations, Scanner scanner) {
        if (CheckRegistrationList.isEmpty(registrations)) return;
        Prompt.id();
        String enter = scanner.nextLine().trim();
        boolean found = false;
        for (Registration reg : registrations) {
            if (Search.search(reg, "id", enter)) {
                Display.displayHeader();
                Display.displayInfo(reg);
                System.out.println("Are you sure you want to delete this registration?: ");
                String decide = scanner.nextLine();
                if (decide.equalsIgnoreCase("Y"))
                {
                    registrations.remove(reg);
                }

                found = true;
                break;
            }
        }
        if (!found) System.out.println(Announce.notYetRegist);
    }
}
