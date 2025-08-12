package Source.feature;

import java.util.ArrayList;
import java.util.Scanner;

import Source.model.Registration;
import Source.service.CalculateTuition;
import Source.service.CheckRegistrationList;
import Source.service.CheckValid;
import Source.service.Display;
import Source.service.FixWhiteSpaceName;
import Source.service.Search;
import Source.util.Announce;
import Source.util.Prompt;

public class UpdateReg {
    public static void updateReg(ArrayList<Registration> registrations, Scanner scanner) {
        if (CheckRegistrationList.isEmpty(registrations)) return;
        Prompt.id();
        String enter = scanner.nextLine().trim();
        boolean found = false;
        for (Registration reg : registrations) {
            if (Search.search(reg, "id", enter)) {
                Display.displayHeader();
                Display.displayInfo(reg);
                System.out.println("Enter new information: ");
                Prompt.name();
                String name = scanner.nextLine().trim();
                if (!name.isEmpty()) {
                    if (CheckValid.name(name)) {
                        name = FixWhiteSpaceName.fixWSN(name);
                        reg.setName(name);
                    }
                }

                Prompt.phone();
                String phone = scanner.nextLine().trim();
                if (!phone.isEmpty()) {
                    if (CheckValid.phone(phone)) {
                        reg.setPhone(phone);
                        reg.setTuition(CalculateTuition.tuition(phone));
                    }
                }

                Prompt.email();
                String email = scanner.nextLine().trim();
                if (!email.isEmpty()) {
                    if (CheckValid.email(email)) {
                        reg.setEmail(email);
                    }
                }

                Prompt.mountain();
                String mountain = scanner.nextLine().trim();
                if (!mountain.isEmpty()) {
                    if (CheckValid.mountain(mountain)) {
                        reg.setMountain(mountain);
                    }
                }

                found = true;
                break;
            }
        }
        if (!found) System.out.println(Announce.notYetRegist);
    }
}
