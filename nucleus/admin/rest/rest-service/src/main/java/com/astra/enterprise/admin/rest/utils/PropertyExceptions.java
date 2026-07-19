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


package com.astra.enterprise.admin.rest.utils;

import java.util.ArrayList;
import java.util.List;

/**
 * @author tmoreau
 */
public class PropertyExceptions extends Exception {

    private List<PropertyException> propertyExceptions = new ArrayList<PropertyException>();

    public PropertyExceptions() {
        super();
    }

    public void add(PropertyException pe) {
        this.propertyExceptions.add(pe);
    }

    public void add(PropertyExceptions pes) {
        for (PropertyException pe : pes.getPropertyExceptions()) {
            add(pe);
        }
    }

    public List<PropertyException> getPropertyExceptions() {
        return this.propertyExceptions;
    }
}

