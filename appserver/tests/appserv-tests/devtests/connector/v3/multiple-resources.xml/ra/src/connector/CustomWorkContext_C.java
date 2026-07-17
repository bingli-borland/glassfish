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

import com.sun.enterprise.connectors.work.context.CustomWorkContext_B;


public class CustomWorkContext_C extends CustomWorkContext_B {

    public String getName() {
        return "CustomWorkContex_C";
    }

    public String getDescription() {
        return "CustomWorkContex_C";
    }
}
