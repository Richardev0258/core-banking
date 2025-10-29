package co.credibanco.corebanking.util;

public class PanUtil {

    /**
     * Mask PAN: keep first 6 and last 4, replace middle with '*' (same count as replaced digits).
     * Example: 1234567890123456 -> 123456******3456
     */
    public static String mask(String pan) {
        if (pan == null) return null;
        int len = pan.length();
        if (len <= 10) return pan; // nothing to mask
        int keepStart = 6;
        int keepEnd = 4;
        int middle = len - keepStart - keepEnd;
        if (middle <= 0) return pan;
        StringBuilder sb = new StringBuilder();
        sb.append(pan.substring(0, keepStart));
        for (int i = 0; i < middle; i++) sb.append('*');
        sb.append(pan.substring(len - keepEnd));
        return sb.toString();
    }
}
