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
 * InputParamValue.java
 *
 * Created on March 13, 2002
 * @author  Daniel Tonn
 */
package com.sun.jdo.spi.persistence.support.sqlstore.sql.generator;

import org.netbeans.modules.dbschema.ColumnElement;

/**
 * An extended InputValue which represents a query input parameter value.
 * This class holds the index of the parameter, which is used
 * to get the real value for binding the input parameter. 
 */
public class InputParamValue extends InputValue 
{    
    /**
     * Constructor.
     * @param index parameter index
     * @param columnElement The ColumnElment to which this parameter will be
     * bound
     */
    public InputParamValue(Integer index, ColumnElement columnElement) {
        super(index, columnElement);
    }

    public Integer getParamIndex() {
        return (Integer) getValue();
    }
}
