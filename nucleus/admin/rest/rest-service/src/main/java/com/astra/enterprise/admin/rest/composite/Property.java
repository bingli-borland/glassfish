/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.admin.rest.composite;

import javax.validation.constraints.NotNull;
import org.jvnet.hk2.annotations.Service;

/**
 * This model represents an arbitrary name/value pair that can be attached to 
 * a number of different configuration objects.
 */
@Service
public interface Property extends RestModel {
    /**
     * Property name
     */
    @NotNull
    String getName();
    void setName(String name);

    /**
     * Property value
     */
    String getValue();
    void setValue(String value);
}
