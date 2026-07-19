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


package com.sun.jts.pi;

import org.omg.CORBA.Policy;
import org.omg.CORBA.LocalObject;

import org.omg.CosTransactions.EITHER;
import org.omg.CosTransactions.InvocationPolicy;
import org.omg.CosTransactions.INVOCATION_POLICY_TYPE;

/**
 * This is the InvocationPolicy object which holds an appropriate policy value.
 *
 * @author Ram Jeyaraman 11/11/2000
 * @version 1.0
 */
public class InvocationPolicyImpl
        extends LocalObject implements InvocationPolicy {

    private short value = EITHER.value;

    public InvocationPolicyImpl() {
        this.value = EITHER.value;
    }

    public InvocationPolicyImpl(short value) {
        this.value = value;
    }

    // org.omg.CosTransactions.InvocationPolicyOperations implementation

    public short value() {
        return this.value;
    }

    // org.omg.CORBA.PolicyOperations implementation

    public int policy_type() {
	return INVOCATION_POLICY_TYPE.value;
    }

    public Policy copy() {
	return new InvocationPolicyImpl(this.value);
    }

    public void destroy() {
	value = EITHER.value;
    }

    public String toString() {
	return "InvocationPolicy[" + this.value + "]";
    }
}
