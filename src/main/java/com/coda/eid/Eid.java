package com.coda.eid;

public class Eid {
    public static boolean isvalidEid(String eid) {
        return eid != null && eid.length() == 8;
    }
}
