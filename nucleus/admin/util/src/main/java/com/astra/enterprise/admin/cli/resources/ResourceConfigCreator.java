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


package com.astra.enterprise.admin.cli.resources;

import java.lang.annotation.*;

/**
 * Created by IntelliJ IDEA.
 * User: naman
 * Date: 30/7/12
 * Time: 3:31 PM
 * To change this template use File | Settings | File Templates.
 */

/*
@ResourceConfigCreator annotation is used to indicate the creator of the resource.

The valid values can be a creator for a particular resource-type (eg: create-jdbc-resource, create-mail-resource)

While creating resource-ref for a particular resource-type, this commandName would be used to validate
the target type as not all resources might support all the targets.
 */
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Target(ElementType.TYPE)
public @interface ResourceConfigCreator {
    String commandName();
}
