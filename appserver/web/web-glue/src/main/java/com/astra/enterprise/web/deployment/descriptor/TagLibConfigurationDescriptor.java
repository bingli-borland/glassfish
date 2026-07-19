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

import java.io.Serializable;
import javax.servlet.descriptor.TaglibDescriptor;

/** 
 * This descriptor represent the information about a tag library used in a 
 * web application.
 *
 * @author Danny Coward
 */

public class TagLibConfigurationDescriptor
        implements Serializable, TaglibDescriptor {

    private String uri; 
    private String location;
    
    /** 
     * Default constructor.
     */
    public TagLibConfigurationDescriptor() {
    }
    
    /** 
     * Construct a tag library configuration with the given location and URI.
     * @param the URI.
     * @param the location.
     */
    public TagLibConfigurationDescriptor(String uri, String location) {
	this.uri = uri;
	this.location = location;
    }
    
    /**
     * Sets the URI of this tag lib.
     * @param the URI of the tag library.
     */
    public void setTagLibURI(String uri) {
        this.uri = uri;
    }
    
    /**
     * Return the URI of this tag lib.
     * @return the URI of the tag library.
     */
    public String getTagLibURI() {
	if (this.uri == null) {
	    this.uri = "";
	}
	return this.uri;
    }

    public String getTaglibURI() {
        return getTagLibURI();
    }

    /**
     * Describe the location of the tag library file.
     * @param the location of the tag library.
     */
    public void setTagLibLocation(String location) {
        this.location = location;
    }
    
    /**
     * Describes the location of the tag library file.
     * @return the location of the tag library.
     */
    public String getTagLibLocation() {
	if (this.location == null) {
	    this.location = "";
	}
	return this.location;
    }

    public String getTaglibLocation() {
        return getTagLibLocation();
    }
    
    /** 
     * Return a formatted String representing my state.
     */
    public void print(StringBuffer toStringBuffer) {
	toStringBuffer.append("TGLIB: ").append(uri).append(", ").append(location);
    }
    
}
