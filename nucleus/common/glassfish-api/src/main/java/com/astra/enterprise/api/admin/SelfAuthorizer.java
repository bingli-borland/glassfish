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


package com.astra.enterprise.api.admin;

import java.util.Map;
import javax.security.auth.Subject;

/**
 * Represents the ability (and responsibility) of an AdminCommand implementation
 * to provide its own authorization logic, instead of relying on the command
 * framework and the AccessRequired annotation to do so.
 * <p>
 * Commands with complicated authorization requirements will implement this
 * interface, in addition to the AdminCommand interface.
 * 
 * @author tjquinn
 */
public interface SelfAuthorizer {
    
    /**
     * Tells whether the Subject is authorized to execute the AdminCommand
     * which implements this interface.
     * <p>
     * Note that the command framework will have injected parameter values
     * into fields annotated with @Param before invoking this method, so the
     * logic in isAuthorized can use those parameters in making its decision.
     * 
     * @param ctx the AdminCommandContext for the current command execution
     * @return true if the Subject (recorded in the command context) can run the command; false otherwise.
     */
    public void authorize(Subject s, Map<String,Object> env);
    
}
