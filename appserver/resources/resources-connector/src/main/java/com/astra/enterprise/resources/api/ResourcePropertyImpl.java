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


package com.astra.enterprise.resources.api;

import com.sun.enterprise.repository.ResourceProperty;

import java.io.Serializable;

public class ResourcePropertyImpl implements ResourceProperty,
    Serializable {

    private String name_;
    private Object value_;

    public ResourcePropertyImpl(String name) {
        name_  = name;
        value_ = null;
    }

    public ResourcePropertyImpl(String name, Object value) {
        name_  = name;
        value_ = value;
    }

    public String getName() {
        return name_;
    }

    public Object getValue() {
        return value_;
    }

    public void setValue(Object value) {
        value_ = value;
    }

    public int hashCode() {
        return name_.hashCode();
    }

    public boolean equals(Object other) {
        boolean equal = false;
        if( other instanceof ResourceProperty ) {
            ResourceProperty otherProp = (ResourceProperty) other;
            equal = this.name_.equals(otherProp.getName());
        }
        return equal;
    }

    public String toString() {
        return "ResourceProperty : < " + getName() + " , " + getValue() +
            " >";
    }
}
