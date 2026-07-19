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


package connector;

import javax.resource.spi.*;

public abstract class AbstractAdminObject {

    @ConfigProperty(
            defaultValue = "NORESET",
            type = java.lang.String.class
    )
    private String resetControl;

    public void setResetControl (String value) {
        resetControl = value;
    }

    public String getResetControl () {
        return resetControl;
    }
}
