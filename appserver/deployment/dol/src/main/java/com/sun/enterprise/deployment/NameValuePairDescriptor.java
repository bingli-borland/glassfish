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


package com.sun.enterprise.deployment;

import com.astra.enterprise.deployment.common.Descriptor;

/**
 * This descriptor describes a name value pair association 
 *
 * @author Jerome Dochez
 */
public class NameValuePairDescriptor extends Descriptor {
    
    private String value=null;
    
    /**
    * copy constructor.
    */
    public NameValuePairDescriptor(NameValuePairDescriptor other) {
	super(other);
	value = other.value;
    }

    /**
    * standard constructor.
    */
    public NameValuePairDescriptor() {
	super();
    }

    /**
     * set the value
     */
    public void setValue(String value) {
        this.value = value;
    }
    
    /**
     * @return the value
     */
    public String getValue() {
        return value;        
    }
    
    /**
     * @return a string describing the values I hold
     */
    public void print(StringBuffer toStringBuffer) {
        toStringBuffer.append("\nProp : ").append(getName()).append("->").append(value);
    }

}
