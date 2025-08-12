package Source.service;

import java.util.ArrayList;

import Source.model.Registration;
import Source.util.Announce;

public class CheckRegistrationList {
    public static boolean isEmpty(ArrayList<Registration> registrations) {
        if (registrations.size() == 0) {
            System.out.println(Announce.noRegistration);
            return true;
        }
        return false;
    }
}
