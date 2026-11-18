package com.coda.eid;

public class Eid {
    private static final int MODULO_KEY = 97;

    public static boolean isValid(String eid) {
        return hasValidFormat(eid)
                && hasValidSex(eid)
                && hasValidSerialNumber(eid)
                && hasValidControlKey(eid);
    }

    // Exactement 8 chiffres
    private static boolean hasValidFormat(String eid) {
        return eid != null && eid.matches("\\d{8}");
    }

    // Position 1 : sexe (1, 2 ou 3)
    private static boolean hasValidSex(String eid) {
        char sex = eid.charAt(0);
        return sex >= '1' && sex <= '3';
    }

    // Position 4-6 : numéro de série (ne doit pas être 000)
    public static boolean hasValidSerialNumber(String eid) {
        return !eid.startsWith("000", 3);
    }

    // Positions 7-8 : clés de contrôle
    private static boolean hasValidControlKey(String eid) {
        int number = Integer.parseInt(eid.substring(0, 6));
        int key = Integer.parseInt(eid.substring(6, 8));
        return key == (MODULO_KEY - (number % MODULO_KEY));
    }
}
