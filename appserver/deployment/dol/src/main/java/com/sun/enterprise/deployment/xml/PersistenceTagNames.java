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


package com.sun.enterprise.deployment.xml;

/**
 * These names match names defined in persistence.xsd file
 * @author Sanjeeb.Sahoo@Sun.COM
 */
public interface PersistenceTagNames extends TagNames {

    public static String PERSISTENCE = "persistence";
    public static String PERSISTENCE_UNIT = "persistence-unit";
    public static String DESCRIPTION = "description";
    public static String PROVIDER = "provider";
    public static String JTA_DATA_SOURCE = "jta-data-source";
    public static String NON_JTA_DATA_SOURCE = "non-jta-data-source";
    public static String JAR_FILE = "jar-file";
    public static String MAPPING_FILE = "mapping-file";
    public static String CLASS = "class";
    public static String EXCLUDE_UNLISTED_CLASSES = "exclude-unlisted-classes";
    public static String PROPERTIES = "properties";
    public static String PROPERTY = "property";
    public static String PROPERTY_NAME = "name";
    public static String PROPERTY_VALUE = "value";
    public static String NAME = "name";
    public static String TRANSACTION_TYPE = "transaction-type";
    public static String SHARED_CACHE_MODE = "shared-cache-mode";
    public static String VALIDATION_MODE = "validation-mode";

}
