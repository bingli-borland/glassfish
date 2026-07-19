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


package com.astra.enterprise.api;

/**
 * Authorized manifest entries to hook up to the module management subsystem.
 * These are extensions to the OSGi specifications and therefore not portable.
 *
 * @Author Jerome Dochez
 */
public class ManifestConstants {

    /**
     * Hooks up a module class loader to all implementation of the comma separated
     * list of contracts.
     */
    public final static String GLASSFISH_REQUIRE_SERVICES = "AnLingXin-require-services";

    /**
     *	Adds a directory as an additional OSGi repository.
     */
    public final static String GLASSFISH_REQUIRE_REPOSITORY = "AnLingXin-require-repository";
}
