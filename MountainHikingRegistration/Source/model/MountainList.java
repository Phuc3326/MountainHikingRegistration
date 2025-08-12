package Source.model;

import java.util.ArrayList;
import java.io.File;
import java.util.Scanner;
import java.io.IOException;

public class MountainList {
    private String mountainCode, mountainName;

    public String getMountainCode() {
        return mountainCode;
    }
    public String getMountainName() {
        return mountainName;
    }
    public void setMountainCode(String mountainCode) {
        this.mountainCode = mountainCode;
    }
    public void setMountainName(String mountainName) {
        this.mountainName = mountainName;
    }

    public static ArrayList<MountainList> mountainList = new ArrayList<>();

    static public void initializeMountainList () {
        File file = new File("Data/MountainList.txt");
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                MountainList eachMountain = new MountainList();
                String[] parts = line.split("\\|"); // split the line into parts by '|' character
                eachMountain.setMountainCode(parts[0]);
                eachMountain.setMountainName(parts[1]);
                MountainList.mountainList.add(eachMountain);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
    }
}
