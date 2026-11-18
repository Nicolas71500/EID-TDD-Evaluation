package com.coda.eid;

public class Eid {
    public static boolean isValid(String eid) {
        return eid != null && eid.matches("\\d{8}") && eid.charAt(0) >= '1' && eid.charAt(0) <= '3';
    }
}
