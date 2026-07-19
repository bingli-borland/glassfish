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


package com.sun.enterprise.admin.remote;

import java.io.Serializable;
import com.astra.enterprise.api.ActionReport;
import com.astra.enterprise.api.admin.AdminCommandState;

/** Basic implementation. Good for unmarshaling. 
 *
 * @author mmares
 */
public class AdminCommandStateImpl implements AdminCommandState, Serializable {
    
    private static final long serialVersionUID = 1L;
    
    protected State state = State.PREPARED;
    protected ActionReport actionReport;
    private boolean payloadIsEmpty;
    protected String id;


    public AdminCommandStateImpl(final State state, final ActionReport actionReport, 
            final boolean payloadIsEmpty, final String id) {
        this.state = state;
        this.actionReport = actionReport;
        this.payloadIsEmpty = payloadIsEmpty;
        this.id = id;
    }

    public AdminCommandStateImpl(String id) {
        this(State.PREPARED, null, true, id);
    }
    
    @Override
    public State getState() {
        return this.state;
    }

    @Override
    public void complete(ActionReport actionReport) {
        this.actionReport = actionReport;
        if (getState().equals(State.REVERTING)) {
            setState(State.REVERTED);
        } else {
            setState(State.COMPLETED);
        }
    }

    @Override
    public ActionReport getActionReport() {
        return this.actionReport;
    }

    @Override
    public boolean isOutboundPayloadEmpty() {
        return this.payloadIsEmpty;
    }
    
    @Override
    public String getId() {
        return this.id;
    }
    
    protected void setState(State state) {
        this.state = state;
    }
    
}
