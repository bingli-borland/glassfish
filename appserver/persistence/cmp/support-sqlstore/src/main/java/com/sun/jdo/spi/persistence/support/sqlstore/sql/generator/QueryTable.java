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
 * SqlQueryTable.java
 *
 * Create on March 3, 2000
 *
 */

package com.sun.jdo.spi.persistence.support.sqlstore.sql.generator;

import com.sun.jdo.spi.persistence.support.sqlstore.model.TableDesc;

import java.util.ArrayList;


/**
 */
public class QueryTable extends Object {
    public int joinOp;

    //
    // array of SqlQueryTable
    //
    public ArrayList nextTable;

    public StringBuffer onClause;

    public QueryTable prevTable;

    private TableDesc tableDesc;

    private TableIndex tableIndex;

	public QueryTable(TableDesc tableDesc) {
		this.tableDesc = tableDesc;
	}
	
	public TableDesc getTableDesc() {
		return tableDesc;
	}

	public TableIndex getTableIndex() {
		return tableIndex;
	}

	public void setTableIndex(TableIndex index) {
		this.tableIndex = index;
	}
}
