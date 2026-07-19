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


package com.sun.enterprise.deployment;

import com.astra.enterprise.deployment.common.Descriptor;

/**
 * Created with IntelliJ IDEA.
 * User: naman
 * Date: 7/9/12
 * Time: 11:50 AM
 * To change this template use File | Settings | File Templates.
 */
public class ResourcePropertyDescriptor extends Descriptor {

    private String name;
    private String value;

    public void setName(String name) {
        this.name = name;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public String getValue() {
        return value;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o instanceof ResourcePropertyDescriptor) {
            ResourcePropertyDescriptor that = (ResourcePropertyDescriptor) o;
            String thatName = that.getName();
            if (thatName != null && this.name != null && this.name.equals(thatName)) {
                String thatValue = that.getValue();
                if (thatValue != null && this.value != null && this.value.equals(thatValue)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int result = 17;
        result = 37 * result + getName().hashCode();
        return result;
    }
}
