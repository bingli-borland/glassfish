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


package com.sun.enterprise.deployment.node.ws;

/**
 * Constants used across weblogic webservices descriptor.
 *
 * @author Rama Pulavarthi
 */
public class WLDescriptorConstants {

    /**
     * Web Logic WebServices descriptor entry
     */
    private static final String WL_WEBSERVICES_ENTRY = "weblogic-webservices.xml";

    /**
     * Web Logic WebServices descriptor entry in a web jar
     */
    public static final String WL_WEB_WEBSERVICES_JAR_ENTRY = "WEB-INF/" + WL_WEBSERVICES_ENTRY;

    /**
     * Web Logic  WebServices descriptor entry in an ejb jar
     */
    public static final String WL_EJB_WEBSERVICES_JAR_ENTRY = "META-INF/" + WL_WEBSERVICES_ENTRY;

    public static final String WL_WEBSERVICES_XML_NS = "http://xmlns.oracle.com/weblogic/weblogic-webservices";

    public static final String WL_WEBSERVICES_XML_SCHEMA = "weblogic-webservices.xsd";

    public static final String WL_WEBSERVICES_SCHEMA_LOCATION = "http://www.oracle.com/technology/weblogic/weblogic-webservices/1.0" + "/" + WL_WEBSERVICES_XML_SCHEMA;


}
