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


package com.astra.enterprise.admin.rest.composite.metadata;

/**
 * An implementation of this interface will allow for the generation/calculation of default values for those situations
 * where such values are dependent on other values in the running system.  For example, a default account name can not
 * conflict with an existing account, so such an implementation would apply logic to calculate a reasonable default that
 * is not currently in use in the system.
 * @author jdlee
 */
public interface DefaultsGenerator {
    /**
     * Generate/calculate the default value for the property of the given name.
     * @param propertyName
     * @return
     */
    Object getDefaultValue(String propertyName);
}
