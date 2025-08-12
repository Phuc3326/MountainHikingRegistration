package Source.feature;

import java.util.ArrayList;

import Source.model.Registration;
import Source.service.Display;

public class DisplayReg {
    public static void displayReg(ArrayList<Registration> registrations) {
        Display.displayHeader();
        for (Registration reg : registrations) {
            Display.displayInfo(reg);
        }
        if (registrations.isEmpty()) System.out.println("There are no registrations now");
    }
}
