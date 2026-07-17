/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package test;

class Record {

    private static String data = "";
    
    static void addData(String a) {
        data += a;
    }

    static String getData() {
        return data;
    }
}
