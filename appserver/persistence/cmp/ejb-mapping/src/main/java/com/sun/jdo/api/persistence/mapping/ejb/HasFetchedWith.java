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


/*
 * HasFetchedWith.java
 *
 * Created on March 22, 2002, 12:57 PM
 */

package com.sun.jdo.api.persistence.mapping.ejb;

import com.sun.jdo.api.persistence.mapping.ejb.beans.FetchedWith;

/**
 *
 * @author  vkraemer
 * @version 1.0
 */
public interface HasFetchedWith {

    public FetchedWith getFetchedWith();
    
    public void setFetchedWith(FetchedWith fw);
    
}

