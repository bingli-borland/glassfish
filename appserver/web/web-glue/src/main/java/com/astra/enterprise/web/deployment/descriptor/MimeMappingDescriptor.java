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

import com.sun.enterprise.deployment.web.MimeMapping;

import java.io.Serializable;

    /*** I represent a mapping between a mime type and a file extension for specifiying how
    * to handle mime types in a J2EE WAR.
    *@author Danny Coward
    */

public class MimeMappingDescriptor implements MimeMapping, Serializable {
    private String extension;
    private String mimeType;
    
    /** copy constructor */
    public MimeMappingDescriptor(MimeMappingDescriptor other) {
	// super(other);
	extension = other.extension;
	mimeType = other.mimeType;
    }

    /** Construct the mapping for the given extension to the given mime type. */
    public MimeMappingDescriptor(String extension, String mimeType) {
	this.extension = extension;
	this.mimeType = mimeType;
    }
    
    /* Default constructor. */
    public MimeMappingDescriptor() {
    }

    /** Return the filename extension for this mapping. */
    public String getExtension() {
	if (this.extension == null) {
	    this.extension = "";
	}
	return this.extension;
    }
    
    /** Set the filename extension for this mapping. */
    public void setExtension(String extension) {
	this.extension = extension;
    }
    
    /** Get the mime type for this mapping. */
    public String getMimeType() {
	if (this.mimeType == null) {
	    this.mimeType = "";
	}
	return this.mimeType;
    }
    /** Set the mime type for this mapping. */
    public void setMimeType(String mimeType) {
	this.mimeType = mimeType;
    }
    /** My pretty format. */
    public void print(StringBuffer toStringBuffer) {
	toStringBuffer.append("MimeMapping: ").append(this.getExtension()).append("@").append(this.getMimeType());
    }

}
