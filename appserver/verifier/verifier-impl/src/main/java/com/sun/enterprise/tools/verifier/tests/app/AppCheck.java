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


package com.sun.enterprise.tools.verifier.tests.app;
import com.sun.enterprise.tools.verifier.*;
import com.sun.enterprise.deployment.*;

/**
 * The Application interface, which all applications tests implement
 */

public interface AppCheck {

    Result check(Application descriptor); 
}
