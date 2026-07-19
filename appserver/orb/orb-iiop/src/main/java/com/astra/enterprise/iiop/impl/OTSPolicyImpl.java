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


package com.astra.enterprise.iiop.impl;


import org.omg.CORBA.Policy;
import org.omg.CORBA.LocalObject;

import org.omg.CosTransactions.ADAPTS;
import org.omg.CosTransactions.FORBIDS;
import org.omg.CosTransactions.REQUIRES;
import org.omg.CosTransactions.OTSPolicy;
import org.omg.CosTransactions.OTS_POLICY_TYPE;
import org.omg.PortableInterceptor.AdapterStateHelper;

public class OTSPolicyImpl extends LocalObject implements OTSPolicy {

    // class constants

    public static final OTSPolicyImpl _ADAPTS = new OTSPolicyImpl(ADAPTS.value);
    public static final OTSPolicyImpl _FORBIDS = new OTSPolicyImpl(FORBIDS.value);
    public static final OTSPolicyImpl _REQUIRES = new OTSPolicyImpl(REQUIRES.value);

    // instance variables

    private short value = FORBIDS.value;

    // constructor

    public OTSPolicyImpl() {
        this.value = ADAPTS.value;
    }

    public OTSPolicyImpl(short value) {
        this.value = value;
    }

    // org.omg.CosTransactions.OTSPolicyOperations implementation

    public short value() {
        return this.value;
    }

    // org.omg.CORBA.PolicyOperations implementation

    public int policy_type() {
	return OTS_POLICY_TYPE.value;
    }

    public Policy copy() {
	return new OTSPolicyImpl(this.value);
    }

    public void destroy() {
	value = FORBIDS.value;
    }

    public String toString() {
	return "OTSPolicy[" + this.value + "]";
    }
}
