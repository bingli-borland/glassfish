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


package connector;

import javax.resource.spi.work.WorkContext;

public class UnsupportedWorkContext implements WorkContext {
    public String getName() {
        return "unsupportedWorkContext";
    }

    public String getDescription() {
        return "unsupportedWorkContext";
    }
}
