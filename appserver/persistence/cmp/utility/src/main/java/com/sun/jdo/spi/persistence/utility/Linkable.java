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
 * ConnectionImpl.java
 *
 * Create on March 3, 2000
 */

package com.sun.jdo.spi.persistence.utility;


/**
 * This file defines a linkable interface.  Any object that needs
 * to be a member of com.forte.util.DoubleLinkedList should implement
 * this interface.
 */
public interface Linkable
{
	public Linkable getNext();
	public Linkable getPrevious();
	public void setNext(Linkable node);
	public void setPrevious(Linkable node);
}

