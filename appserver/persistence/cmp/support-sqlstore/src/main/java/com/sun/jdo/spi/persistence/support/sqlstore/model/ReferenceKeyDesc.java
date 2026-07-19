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
 * ReferenceKeyDesc.java
 *
 * Create on March 3, 2000
 *
 */

package com.sun.jdo.spi.persistence.support.sqlstore.model;



/**
 * This class encapsulate the association of two KeyDescs.
 * It can be used to represent the inheritance key or 
 * the reference key between primary and secondary tables.
 */
public class ReferenceKeyDesc extends Object {
    private KeyDesc referencingKey;

    private KeyDesc referencedKey;

    private TableDesc table;

	public ReferenceKeyDesc(TableDesc table, 
							KeyDesc referencingKey,
							KeyDesc referencedKey) {
		this.referencingKey = referencingKey;
		this.referencedKey = referencedKey;
		this.table = table;
	}

	public KeyDesc getReferencingKey() {
		return referencingKey;
	}

	public KeyDesc getReferencedKey() {
		return referencedKey;
	}

	public TableDesc getTableDesc() {
		return table;
	}
}
