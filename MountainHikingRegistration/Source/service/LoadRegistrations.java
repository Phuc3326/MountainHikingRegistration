package Source.service;

import java.util.ArrayList;

import Source.model.Registration;

import java.io.ObjectInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.File;

// Read the data from registrations.dat file when starting runing the program
@SuppressWarnings("unchecked")
public class LoadRegistrations {
    public static void loadRegistrations(ArrayList<Registration> registrations) {
        File file = new File("Data/registrations.dat");

        if (!(file.length() == 0)) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("Data/registrations.dat"))) {
            registrations.addAll((ArrayList<Registration>) ois.readObject());
            }
            catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            }
        }
    }
}