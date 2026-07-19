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

import java.util.*;
/**
 */
public class LocaleEncodingMappingListDescriptor extends Descriptor {
    
    private Set<LocaleEncodingMappingDescriptor> list = null;
        
    /*
     * standard constructor 
     */
    public LocaleEncodingMappingListDescriptor() {
    }

    /*
     * copy constructor 
     */
    public LocaleEncodingMappingListDescriptor(LocaleEncodingMappingListDescriptor other) {
	super(other);
	if (other.list != null) {
	    list = new HashSet();
	    for (Iterator i = other.list.iterator(); i.hasNext();) {
		LocaleEncodingMappingDescriptor lemd = (LocaleEncodingMappingDescriptor)i.next();
		list.add(new LocaleEncodingMappingDescriptor(lemd));
	    }
	} else {
	    list = null;
	}
    }

    public Set<LocaleEncodingMappingDescriptor> getLocaleEncodingMappingSet() {
	if(list == null) {
	    list = new HashSet<LocaleEncodingMappingDescriptor>();
	}
	return list;
    }

    public Enumeration getLocaleEncodingMappings() {
	return (new Vector(this.getLocaleEncodingMappingSet())).elements();
    }

    public void addLocaleEncodingMapping(LocaleEncodingMappingDescriptor desc) {
	getLocaleEncodingMappingSet().add(desc);
    }

    public void removeLocaleEncodingMapping(LocaleEncodingMappingDescriptor desc) {
	getLocaleEncodingMappingSet().remove(desc);
    }

    /**
     * @return a string describing the values I hold
     */
    public void print(StringBuffer toStringBuffer) {
        toStringBuffer.append("\nProp : ").append(list);
    }
}
