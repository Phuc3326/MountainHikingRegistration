package Source.model;

public class Fee {
    final private static String nonDiscount = "6000000";
    final private static String Discount = "3900000";

    public static String getDiscount() {
        return Discount;
    }
    public static String getNondiscount() {
        return nonDiscount;
    }
}
