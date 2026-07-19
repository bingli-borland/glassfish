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
 */
public class LocaleEncodingMappingDescriptor extends Descriptor {
    
    private String locale = "en";
    private String encoding = "UTF-8";
     
    /*
     * standard constructor 
     */
    public LocaleEncodingMappingDescriptor() {
    }

    /*
     * copy constructor 
     */
    public LocaleEncodingMappingDescriptor(LocaleEncodingMappingDescriptor other) {
	super(other);
	locale = other.locale;
	encoding = other.encoding;
    }

    /**
     * set the locale
     */
    public void setLocale(String value) {
        locale = value;
    }
    
    /**
     * set the encoding
     */
    public void setEncoding(String value) {
        encoding = value;
    }

    /**
     * @return the locale
     */
    public String getLocale() {
        return locale;        
    }
    
    /**
     * @return the encoding
     */
    public String getEncoding() {
        return encoding;        
    }
    
    /**
     * @return a string describing the values I hold
     */
    public void print(StringBuffer toStringBuffer) {
        toStringBuffer.append("\nProp : ").append(getLocale()).append("->").append(getEncoding());
    }
}
