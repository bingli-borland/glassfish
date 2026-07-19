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


package com.astra.enterprise.admin.rest.generator;

class CollectionLeafMetaData {
    String postCommandName;
    String deleteCommandName;
    String displayName;

    CollectionLeafMetaData(String postCommandName, String deleteCommandName, String displayName) {
        this.postCommandName = postCommandName;
        this.deleteCommandName = deleteCommandName;
        this.displayName = displayName;
    }

}
