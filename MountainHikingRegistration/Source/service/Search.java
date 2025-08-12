package Source.service;

import java.util.function.Function;

import Source.model.Registration;
import Source.util.KindOfInfo;

public class Search {
    // Searching matches 100%
    public static boolean search (Registration registration, String kind, String enter) {
        // Functional interface 
        Function<Registration, String> getText = null; 

        switch (kind) {
            case KindOfInfo.id:    
                getText = reg -> reg.getId(); // Use lambda to override the appy() method of Fucntion interface
                break;
            case KindOfInfo.name:
                getText = reg -> reg.getName();
                break;
            case KindOfInfo.mountain:
                getText = reg -> reg.getMountain();
                break;
            case KindOfInfo.tuition:
                getText = reg -> reg.getTuition();
                break;
        }
        // getText.apply() return the String base on the kind of info of registration passed in
        if (enter.equalsIgnoreCase(getText.apply(registration))) {
            return true;
        }
        return false;
    }

    // Searching only need to match a part
    public static boolean searchPart(Registration registration, String kind, String enter) {
        Function<Registration, String> getText = null;

        switch (kind) {
            case KindOfInfo.id:    
                getText = reg -> reg.getId();
                break;
            case KindOfInfo.name:
                getText = reg -> reg.getName();
                break;
        }

        // Convert to lower case to campare to ignore case
        if (getText.apply(registration).toLowerCase().contains(enter.toLowerCase())) {
            return true;
        }
        return false;
    }
}
