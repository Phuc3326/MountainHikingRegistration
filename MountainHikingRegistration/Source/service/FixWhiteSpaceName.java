package Source.service;

public class FixWhiteSpaceName {
    public static String fixWSN (String org) {
        // \\s means kinds of spaces
        // + means more than one space
        // replace with only 1 ' '
        return org.trim().replaceAll("\\s+", " ");
    }
}
