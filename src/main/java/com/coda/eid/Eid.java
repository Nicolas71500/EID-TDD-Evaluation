package com.coda.eid;

public class Eid {
    public static boolean isValid(String eid) {
        return hasValidFormat(eid)
                && hasValidSex(eid)
                && hasValidSerialNumber(eid)
                && hasValidControlKey(eid);
    }

    private static boolean hasValidFormat(String eid) {
        return eid != null && eid.matches("\\d{8}");
    }

    private static boolean hasValidSex(String eid) {
        char sex = eid.charAt(0);
        return sex >= '1' && sex <= '3';
    }

    public static boolean hasValidSerialNumber(String eid) {
        return !eid.startsWith("000", 3);
    }

    private static boolean hasValidControlKey(String eid) {
        int number = Integer.parseInt(eid.substring(0, 6));
        int key = Integer.parseInt(eid.substring(6, 8));
        return key == (97 - (number % 97));
    }
}
