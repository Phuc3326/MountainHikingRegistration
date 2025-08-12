package Source.util;

import Source.model.MountainList;

// Prompt input from user
public class Prompt {
    public static void id () {
        System.out.println("Enter ID student: ");
    }
    public static void name () {
        System.out.println("Enter name: ");
    }
    public static void phone () {
        System.out.println("Enter number phone: ");
    }
    public static void email () {
        System.out.println("Enter email: ");
    }
    public static void mountain () {
        for (int i = 0; i < MountainList.mountainList.size(); i++) {
            System.out.println(MountainList.mountainList.get(i).getMountainName() + " (" +
            MountainList.mountainList.get(i).getMountainCode() + ")");
        }
        System.out.println("Enter the code of the mountain that you want to climb: ");
    }
    public static void searchID () {
        System.out.println("Enter the ID student: ");
    }
}
