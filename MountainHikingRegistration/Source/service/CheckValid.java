package Source.service;

import Source.model.MountainList;
import Source.util.Announce;

public class CheckValid {

    // Check id
    public static boolean id(String idCheck) {
        int length = idCheck.length();
        if (length != 8) {
            System.out.println(Announce.idWrongFormat);
            return false;
        }

        if (!campus(idCheck)) {
            System.out.println(Announce.idWrongFormat);
            return false;
        }
        
        for (int i = 2; i < length; i++) {
            if (idCheck.charAt(i) <  '0' || idCheck.charAt(i) >  '9') {
                System.out.println(Announce.idWrongFormat);
                return false;
            }
        }
        return true;
    }

    // Check name
    public static boolean name(String nameCheck) {
        int length = nameCheck.length();
        if (length < 2 || length > 20) {
            System.out.println(Announce.nameNumbersOfLetters);
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (!(Character.isLetter(nameCheck.charAt(i)) || nameCheck.charAt(i) == ' ')) {
                System.out.println(Announce.nameSpecialCharacter);
                return false;
            }
        }
        return true;
    }

    // Check phone
    public static boolean phone(String phoneCheck) {
        if (phoneCheck.length() != 10) {
            System.out.println(Announce.phoneWrongLength);
            return false;
        }
        if (phoneCheck.charAt(0) != '0') {
            System.out.println(Announce.phoneFirstNum);
            return false;
        }
        for (int i = 1; i < phoneCheck.length(); i++) {
            if (phoneCheck.charAt(i) <  '0' || phoneCheck.charAt(i) >  '9') {
                System.out.println(Announce.phoneWrongFormat);
                return false;
            }
        }
        return true;
    }

    // Check email
    public static boolean email(String emailCheck) {
        // ^ means matching at the start of emailCheck
        // [] means allow containing those kind of characters
        // + means {1, }: at least 1 character
        // Sereprated by '@' character
        // \\. mean sereprated by '.' character. Need \\ because different from @ - a normal character. '.' has functions -> need \\ to escape
        // {2, }: at least 2 character. {n, m} means from n to m characters. {n, } at least n characters. { ,m} maximum m characters
        if (emailCheck.matches("^[A-Za-z0-9.-_%+]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) return true;
        else {
            System.out.println(Announce.emailWrongFormat);
            return false;
        }
    }

    // Check mountain
    public static boolean mountain (String mountainCodeCheck) {
        int numbersOfMountains = MountainList.mountainList.size();
        for (int i = 0; i < numbersOfMountains; i++) {
            if (mountainCodeCheck.equalsIgnoreCase(MountainList.mountainList.get(i).getMountainCode())) {
                return true;
            }
        }
        System.out.println(Announce.mountainNotFound);
        return false;
    }

    // Check campus
    public static boolean campus (String campusCheck) {
        char first = Character.toUpperCase(campusCheck.charAt(0));
        if (!(first == 'S' || first == 'H' || first == 'Q' || first == 'D' || first == 'C')) {
            return false;
        } 
        char second = Character.toUpperCase(campusCheck.charAt(1));
        if (second != 'E') {
            return false;
        }
        return true;
    }
}
