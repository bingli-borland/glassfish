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


package com.astra.enterprise.security.services.impl.authorization;

import com.astra.enterprise.security.services.api.authorization.AzObligations;
import com.astra.enterprise.security.services.api.authorization.AzResult;

import java.text.MessageFormat;

public final class AzResultImpl implements AzResult {
	
	private final Decision decision;
	private final Status status;
	private final AzObligations obligations;
	
	public AzResultImpl(Decision d, Status s, AzObligations o) {
		decision = d;
		status = s;
		obligations = o;
	}

	public Decision getDecision() {
		return decision;
	}

	public Status getStatus() {
		return status;
	}

	public AzObligations getObligations() {
		return obligations;
	}


    @Override
    public String toString() {
        return MessageFormat.format("status={0}, decision=[1]",
            status, decision);
    }
}
