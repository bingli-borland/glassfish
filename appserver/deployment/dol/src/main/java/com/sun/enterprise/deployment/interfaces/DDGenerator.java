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
 * $Id: DDGenerator.java,v 1.3 2005/12/25 04:11:12 tcfujii Exp $
 */

package com.sun.enterprise.deployment.interfaces;

import com.astra.enterprise.deployment.common.Descriptor;

/**
 * This interface defines the common API implemented by dd generator classes
 *
 * @author Sreenivas Munnangi
 */

public interface DDGenerator {

	public void setApplicationDirectory(String applicationDirectory);
	public void setDescriptor(Descriptor descriptor);
	public void generate();

}
