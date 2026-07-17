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


package org.glassfish.tests.ejb.sample;

import javax.ejb.Stateless;

/**
 */
@Stateless
public class OtherEjb {

    public String other() {
        return "I'm Other";
    }
}
