package Source.feature;

import java.util.ArrayList;
import java.util.Scanner;

import Source.model.Registration;
import Source.service.CalculateTuition;
import Source.service.CheckValid;
import Source.service.FixWhiteSpaceName;
import Source.util.Prompt;
import Source.service.IDAlreadyExist;

public class NewReg {
    public static void newReg(ArrayList<Registration> registrations, Scanner scanner) {
        Prompt.id();
        String id = scanner.nextLine().trim();
        Prompt.name();
        String name = scanner.nextLine();
        Prompt.phone();
        String phone = scanner.nextLine().trim();
        Prompt.email();
        String email = scanner.nextLine();
        Prompt.mountain();
        String mountain = scanner.nextLine().trim();

        if (IDAlreadyExist.idAlreadyExist(registrations, id)) {
            System.out.println("This student id was already registed");
            return;
        }

        if (CheckValid.id(id) && CheckValid.name(name) && CheckValid.email(email) && 
        CheckValid.mountain(mountain) && CheckValid.phone(phone)) {
            name = FixWhiteSpaceName.fixWSN(name);
            Registration eachRegistration = new Registration();
            eachRegistration.setId(id);
            eachRegistration.setName(name);
            eachRegistration.setPhone(phone);
            eachRegistration.setMountain(mountain);
            eachRegistration.setEmail(email);
            eachRegistration.setTuition(CalculateTuition.tuition(phone));
            registrations.add(eachRegistration);
            System.out.println("Add new registration successfully");
        }
    }
}
