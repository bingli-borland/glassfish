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

import java.util.Collection;
import com.astra.enterprise.api.admin.CommandProgress;
import org.jvnet.hk2.annotations.Contract;

/**
 *
 * @author mmares
 */
@Contract
public interface CommandProgressRegistry {
    
    public String registr(CommandProgress cp);
    
    public Collection<CommandProgress> list();
    
    public CommandProgress get(String id);
    
}
