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


package com.astra.enterprise.admin.amx.logging;

import org.glassfish.external.arc.Stability;
import org.glassfish.external.arc.Taxonomy;

/**
	Interface which can be applied over the CompositeData returned
	from {@link LogQuery#queryServerLog}.
	
	@since AS 9.0
	@see LogQueryEntry
	@see LogQuery
 */
@Taxonomy(stability = Stability.EXPERIMENTAL)
public interface LogQueryResult
{
    /**
        Get field names for each field of a {@link LogQueryEntry}.
        Log entries in the server <i>log file</i> are of the form:<br>
        <code><pre>[#|DATE|LEVEL|PRODUCT_NAME|MODULE|NAME_VALUE_PAIRS|MESSAGE|#]</pre></code><br>
        The metadata contains most of these fields, but does <b not> contain
        the PRODUCT_NAME or '#' columns.
     */
    public String[]    getFieldNames();
    
    /**
        Return all log entries found by the query <b>not including the field headers</b>.
     */
    public LogQueryEntry[]  getEntries();
}






