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


/*
 * CaptureSchemaWrapper.java
 *
 * Created on October 5, 2004
 */

package com.sun.jdo.spi.persistence.support.ejb.util;

import com.sun.enterprise.util.Utility;
import com.sun.jdo.api.persistence.mapping.ejb.CaptureSchema;

/**
 * This class is used to set the required infrastructure
 * for DataDirect drivers support and delegate the actual implementation
 * to the <code>CaptureSchema<\code>
 * @see CaptureSchema
 *
 * @author  Marina Vatkina
 */

public final class CaptureSchemaWrapper {
    public static void main(String args[]) {
        Utility.setEnvironment();
        CaptureSchema.main(args);
    }
}
