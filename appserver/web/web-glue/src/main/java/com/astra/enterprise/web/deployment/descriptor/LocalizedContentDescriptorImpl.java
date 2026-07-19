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


package com.astra.enterprise.web.deployment.descriptor;

import com.sun.enterprise.deployment.web.LocalizedContentDescriptor;


public class LocalizedContentDescriptorImpl implements LocalizedContentDescriptor, java.io.Serializable {
    private String url;
    private String locale;
    
    public LocalizedContentDescriptorImpl() {
    }
    
    public LocalizedContentDescriptorImpl(String locale, String url) {
	this.locale = locale;
	this.url = url;
    }

    public String getLocale() {
	if (this.locale == null) {
	    this.locale = "";
	}
	return this.locale;
    }
    
    public void setLocale(String locale) {
	this.locale = locale;
    }
    
    public String getUrl() {
	if (this.url == null) {
	    this.url = "";
	}
	return this.url;
    }
	
    public void setUrl(String url) {
	this.url = url;
    }

    public void print(StringBuffer toStringBuffer) {
	toStringBuffer.append("LocalizedContent: ");
	toStringBuffer.append(" locale: ").append(locale);
	toStringBuffer.append(" url: ").append(url);
    }

}
