package com.coda.eid;

public class Eid {
    public static boolean isValid(String eid) {
        return hasValidFormat(eid) && hasValidSex(eid) && hasValidSerialNumber(eid);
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
}
