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


package com.astra.enterprise.resources.naming;

import javax.naming.RefAddr;

/**
 *
 * @author Qingqing Ouyang
 *
 * @see RefAddr
 * @see javax.naming.StringRefAddr
 * @since 1.3
 */

public class SerializableObjectRefAddr extends RefAddr {
    /**
     * Contains the contents of this address.
     * Can be null.
     * @serial
     */
    private Object contents;
    /**
      * Constructs a new instance of SerializableObjectRefAddr
      * using its address type and contents.
      *
      * @param addrType A non-null string describing the type of the address.
      * @param contents The possibly null contents of the address in the
      *                 form of a string.
      */
    public SerializableObjectRefAddr (String addrType, Object contents) {
	super(addrType);
	this.contents = contents;
    }

    /**
      * Retrieves the contents of this address. The result is a string.
      *
      * @return The possibly null address contents.
      */
    public Object getContent() {
	return contents;
    }
}
