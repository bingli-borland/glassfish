/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * bing.li                            2026-07-17                              Initial version
 *
 */


package test;

import com.sun.enterprise.util.uuid.UuidGenerator;

public class MyUuidGenerator implements UuidGenerator {

    public String generateUuid() {
        return "abc";
    }

    public String generateUuid(Object obj) {
        return "abc";
    }

}
