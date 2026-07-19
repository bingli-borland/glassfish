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


 package com.sun.enterprise.security.deployment;

import com.sun.enterprise.deployment.WebResourceCollectionImpl;
import com.sun.enterprise.deployment.web.AuthorizationConstraint;
import com.sun.enterprise.deployment.web.SecurityConstraint;
import com.sun.enterprise.deployment.web.UserDataConstraint;
import com.sun.enterprise.deployment.web.WebResourceCollection;
import com.astra.enterprise.deployment.common.Descriptor;

import java.util.HashSet;
import java.util.Set;


    /** 
    * Objects exhibiting this interface represent a security constraint on the web application
    * that owns them. 
    * @author Danny Coward
    */

public class SecurityConstraintImpl extends Descriptor implements SecurityConstraint, java.io.Serializable {
    private Set<WebResourceCollection> webResourceCollections;
    private AuthorizationConstraint authorizationConstraint;
    private UserDataConstraint userDataConstraint;
    
    /** Default constructor.*/
    public SecurityConstraintImpl() {
    
    }
    
    /** Copy constructor.*/
    public SecurityConstraintImpl(SecurityConstraintImpl other) {
        if (other.webResourceCollections != null) {
	        this.webResourceCollections = new HashSet<WebResourceCollection>();
            for (WebResourceCollection wrc : other.webResourceCollections) {
                webResourceCollections.add(new WebResourceCollectionImpl((WebResourceCollectionImpl)wrc));
            }
        }
        if (other.authorizationConstraint != null) {
            this.authorizationConstraint = new AuthorizationConstraintImpl((AuthorizationConstraintImpl) other.authorizationConstraint);
        }
        if (other.userDataConstraint != null) {
            this.userDataConstraint = new UserDataConstraintImpl();
            this.userDataConstraint.setTransportGuarantee(other.userDataConstraint.getTransportGuarantee());
        }
    }
    
    
    /** Return all the web resource collection.
    */
    public Set<WebResourceCollection> getWebResourceCollections() {
	if (this.webResourceCollections == null) {
	    this.webResourceCollections = new HashSet<WebResourceCollection>();
	}
	return this.webResourceCollections;
    }
    
    /** Adds a web resource collection to this constraint.*/
    public void addWebResourceCollection(WebResourceCollection webResourceCollection) {
        this.getWebResourceCollections().add(webResourceCollection);
    }

    public void addWebResourceCollection(WebResourceCollectionImpl webResourceCollection) {    
        addWebResourceCollection((WebResourceCollection) webResourceCollection);
    }

    /** Removes the given web resource collection from this constraint.*/
    public void removeWebResourceCollection(WebResourceCollection webResourceCollection) {
        this.getWebResourceCollections().remove(webResourceCollection);
    }
    
	/** The authorization constraint. */
    public AuthorizationConstraint getAuthorizationConstraint() {
	return this.authorizationConstraint;
    }
    
    /** Sets the authorization constraint.*/
    public void setAuthorizationConstraint(AuthorizationConstraint authorizationConstraint) {
	this.authorizationConstraint = authorizationConstraint;
    }
    
    /** Sets the authorization constraint.*/
    public void setAuthorizationConstraint(AuthorizationConstraintImpl authorizationConstraint) {
	setAuthorizationConstraint((AuthorizationConstraint) authorizationConstraint);
    }
    
	/** The user data constraint. */
    public UserDataConstraint getUserDataConstraint() {
	return this.userDataConstraint;
    }
	/** Sets the user data constraint. */
    public void setUserDataConstraint(UserDataConstraint userDataConstraint) {
	this.userDataConstraint = userDataConstraint;
    }
    
    public void setUserDataConstraint(UserDataConstraintImpl userDataConstraint) {
	setUserDataConstraint((UserDataConstraint) userDataConstraint);
    }

    /** Returns a formatted String representing of my state.*/
    public void print(StringBuffer toStringBuffer) {
	toStringBuffer.append("SecurityConstraint: ");
	toStringBuffer.append(" webResourceCollections: ").append(webResourceCollections);
	toStringBuffer.append(" authorizationConstraint ").append(authorizationConstraint);
	toStringBuffer.append(" userDataConstraint ").append(userDataConstraint);
    
    }
    
}
