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

import java.util.Enumeration;
import java.util.Hashtable;
import javax.naming.Context;
import javax.naming.Name;
import javax.naming.NamingException;
import javax.naming.RefAddr;
import javax.naming.Reference;
import javax.naming.spi.ObjectFactory;

/**
 * A naming RefAddr for proxying external JNDI context factories
 */
public class ProxyRefAddr extends RefAddr {
	/* Hashtable env that refers to the external JNDI context and
	 * associated environment needed to create the context factory.
	 */
	Hashtable env;

	public ProxyRefAddr(String addrType, Hashtable env) {
		super(addrType);

		this.env = env;
	}

	public Object getContent() {
		return env;
	}
}
