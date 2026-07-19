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


package com.sun.enterprise.deployment.web;

/** 
 * Objects exhibiting this interface represent a lifecycle listener.
 * This represents the <listener-class> XML element in the servlet spec.
 * @author Vivek Nagar
 */

public interface AppListenerDescriptor {

    /** 
     * Return the listener class. 
     * @return the listener class name.
     */
    public String getListener();

    /**
     * Set the listener class.
     * @param the listener class name.
     */
    public void setListener(String listener);

    // add get/set for descriptionGroup
    public String getDescription();
    public void setDescription(String description);

    public void setDisplayName(String name);
    public String getDisplayName();

    public void setLargeIconUri(String largeIconUri);
    public String getLargeIconUri();

    public void setSmallIconUri(String smallIconUri);
    public String getSmallIconUri();
}
