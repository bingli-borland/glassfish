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


package com.astra.enterprise.internal.api;

import javax.security.auth.Subject;
import org.jvnet.hk2.annotations.Contract;

/**
 * Represents an internal system admin.
 * <p>
 * An internal system admin is useful for running commands using
 * the command framework from trusted server code that does not have a
 * previously-authenticated subject on whose behalf the work is being done.
 * For example, autodeployment runs automatically, without a user-linked
 * subject, and internally submits a "deploy" command for execution.
 * <p>
 * It's safer to require such uses to specify an internal system admin rather than
 * to assume that if no subject is specified to authorization then it should
 * be treated as a system admin.
 * 
 * @author tjquinn
 */
@Contract
public interface InternalSystemAdministrator {
    
    public Subject getSubject();
    
}
