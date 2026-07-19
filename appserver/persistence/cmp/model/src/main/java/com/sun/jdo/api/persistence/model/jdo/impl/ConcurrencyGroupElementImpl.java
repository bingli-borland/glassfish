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
 * ConcurrencyGroupElementImpl.java
 *
 * Created on March 2, 2000, 6:37 PM
 */

package com.sun.jdo.api.persistence.model.jdo.impl;

import com.sun.jdo.api.persistence.model.jdo.ConcurrencyGroupElement;

/** 
 *
 * @author raccah
 * @version %I%
 */
public class ConcurrencyGroupElementImpl extends FieldGroupElementImpl 
	implements ConcurrencyGroupElement.Impl
{
	/** Create new ConcurrencyGroupElementImpl with no corresponding name.  
	 * This constructor should only be used for cloning and archiving.
	 */
	public ConcurrencyGroupElementImpl ()
	{
		this(null);
	}

	/** Creates new ConcurrencyGroupElementImpl with the corresponding name 
	 * @param name the name of the element
	 */
	public ConcurrencyGroupElementImpl (String name)
	{
		super(name);
	}
}
