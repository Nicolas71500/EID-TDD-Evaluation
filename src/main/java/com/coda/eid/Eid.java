package com.coda.eid;

public class Eid {
    public static boolean isValid(String eid) {
        return eid != null && eid.matches("\\d{8}");
    }
}
