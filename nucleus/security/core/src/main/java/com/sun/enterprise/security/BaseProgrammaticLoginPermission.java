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


package com.sun.enterprise.security;

import java.security.BasicPermission;


/**
 * Permission for using programmatic login.
 *
 * <P>This permission is used by ProgrammaticLogin to verify whether
 * the invoking code has been granted the use of this interface.
 *
 * <P>The name of this permission is the name of the method being invoked.
 *
 */
public class BaseProgrammaticLoginPermission extends BasicPermission
{
    public BaseProgrammaticLoginPermission(String name)
    {
        super(name);
    }


}
