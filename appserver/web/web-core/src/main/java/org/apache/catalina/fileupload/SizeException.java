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


/**
 * This interface is used to throw an IOException when the request or parts
 * of the multipart exceeds the allowable limited.
 *
 * @author: Kin-man Chung
 */
package org.apache.catalina.fileupload;

import java.io.IOException;

public class SizeException extends IOException {

    public SizeException(String message) {
        super(message);
    }
}
