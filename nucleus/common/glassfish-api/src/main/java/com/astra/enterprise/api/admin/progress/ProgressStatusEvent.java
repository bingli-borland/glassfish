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


package com.astra.enterprise.api.admin.progress;

import com.astra.enterprise.api.admin.ProgressStatus;

/** {@code ProgressStatus} is changed
 *
 * @author mmares
 */
//TODO: Move to AdminUtil if possible. It is now in API only because ProgressStatusImpl is here, too
public abstract class ProgressStatusEvent {
    
    private final String sourceId;

    public ProgressStatusEvent(String sourceId) {
        if (sourceId == null) {
            throw new IllegalArgumentException("id == null");
        }
        this.sourceId = sourceId;
    }

    public String getSourceId() {
        return sourceId;
    }
    
    public abstract ProgressStatus apply(ProgressStatus ps);
    
}
