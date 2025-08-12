package Source.service;

import Source.model.Fee;

// Checking the type of sim then decide the fee
public class CalculateTuition {
    static String[] prefixViettel = {"086", "096", "097", "098",
                              "032", "033", "034", "035", "036", "037", "038", "039"};
    static String[] prefixVNPT = {"088", "091", "094",
                              "083", "084", "085"};

    static boolean isViettelOrVNPT(String phone) {
        // Check Viettel
        for (String pre : prefixViettel) {
            if (phone.startsWith(pre)) {
                return true;
            }
        }

        // Check VNPT
        for (String pre : prefixVNPT) {
            if (phone.startsWith(pre)) {
                return true;
            }
        }

        return false;
    }

    public static String tuition (String phone) {
        if (isViettelOrVNPT(phone)) return Fee.getDiscount();
        return Fee.getNondiscount();
    }
}
