package Source.feature;

import java.util.ArrayList;

import Source.model.Registration;
import Source.util.Announce;

import java.io.ObjectOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class SaveReg {
    public static void saveReg(ArrayList<Registration> registrations) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("Data/registrations.dat"))) {
            oos.writeObject(registrations);
            System.out.println(Announce.saveSuccessfully);
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}
