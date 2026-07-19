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


package com.astra.enterprise.config.support;

import com.astra.enterprise.config.support.TypedChangeEvent;

import java.beans.PropertyVetoException;
import java.beans.VetoableChangeSupport;

/**
 * Support class for sending vetoable events.
 * 
 * @author Jerome Dochez
 */
public class TypedVetoableChangeSupport extends VetoableChangeSupport {

    final private Object source;

    public TypedVetoableChangeSupport(Object sourceBean) {
        super(sourceBean);
        source = sourceBean;
    }

    public void fireVetoableChange(String propertyName, Object oldValue, Object newValue)
        throws PropertyVetoException {

        super.fireVetoableChange(new TypedChangeEvent(source, propertyName, oldValue, newValue));
    }
}
