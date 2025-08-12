package Source.service;

import java.util.ArrayList;

import Source.model.Registration;

public class IDAlreadyExist {
    public static boolean idAlreadyExist (ArrayList<Registration> registrations, String id){
        for (Registration reg : registrations) {
            if (id.equalsIgnoreCase(reg.getId())) return true;
        }
        return false;
    }
}
