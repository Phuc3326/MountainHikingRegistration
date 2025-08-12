package Source.feature;

import java.util.ArrayList;
import java.util.Scanner;

import Source.model.Registration;
import Source.service.CheckRegistrationList;
import Source.service.Display;
import Source.service.FixWhiteSpaceName;
import Source.service.Search;
import Source.util.Prompt;

public class SearchNameReg {
    public static void searchNameReg(ArrayList<Registration> registrations, Scanner scanner) {
        if (CheckRegistrationList.isEmpty(registrations)) return;
        Prompt.name();
        String enter = FixWhiteSpaceName.fixWSN(scanner.nextLine());
        boolean found = false;
        for (Registration reg : registrations) {
            if (Search.searchPart(reg, "name", enter)) {
                if (!found) {
                    System.out.println("The suitable results: ");
                    Display.displayHeader();
                }
                Display.displayInfo(reg);

                found = true;
            }
        }
        if (!found) System.out.println("There is no one has a name like this");
    }
}