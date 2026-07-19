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

/** Progress method was called.
 *
 * @author martinmares
 */
public class ProgressStatusEventComplete extends ProgressStatusEvent implements ProgressStatusMessage {

    private String message;

    public ProgressStatusEventComplete(String progressStatusId, String message) {
        super(progressStatusId);
        this.message = message;
    }

    public ProgressStatusEventComplete(String sourceId) {
        super(sourceId);
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }

    @Override
    public ProgressStatus apply(ProgressStatus ps) {
        ps.complete(message);
        return ps;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 97 * hash + (this.message != null ? this.message.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final ProgressStatusEventComplete other = (ProgressStatusEventComplete) obj;
        if ((this.message == null) ? (other.message != null) : !this.message.equals(other.message)) {
            return false;
        }
        return true;
    }
    
    
}
