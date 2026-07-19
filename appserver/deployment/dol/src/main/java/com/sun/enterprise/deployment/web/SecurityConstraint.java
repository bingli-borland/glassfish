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

import java.util.Set;
import com.sun.enterprise.deployment.MetadataSource;
    /** Objects exhibiting this interface represent a security constraint on the web application
    * that owns them. */

public interface SecurityConstraint {

	/** The collection of URL pattern plus HTTP methods that are constrained. */
    public Set<WebResourceCollection> getWebResourceCollections();
    public void addWebResourceCollection(WebResourceCollection webResourceCollection);
	/** The authorization constraint. */
    public AuthorizationConstraint getAuthorizationConstraint();
    public void setAuthorizationConstraint(AuthorizationConstraint authorizationConstraint);
    
	/** The user data constraint. */
    public UserDataConstraint getUserDataConstraint();
    public void setUserDataConstraint(UserDataConstraint userDataConstraint);

}
