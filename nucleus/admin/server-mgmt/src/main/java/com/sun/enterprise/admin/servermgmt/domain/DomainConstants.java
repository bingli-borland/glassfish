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


package com.sun.enterprise.admin.servermgmt.domain;

public class DomainConstants {

    /** Filename contains encrypted admin credentials. */
    public static final String ADMIN_KEY_FILE = "admin-keyfile";

    /** Name of configuration directory. */
    public static final String CONFIG_DIR = "config";

    /** Name of binary directory. */
    public static final String BIN_DIR = "bin";

    /** The file name stores the basic domain information. */
    public static final String DOMAIN_INFO_XML = "domain-info.xml";

    /** Domain password file name. */
    public static final String DOMAIN_PASSWORD_FILE = "domain-passwords";

    /** Name of directory stores the domain information. */
    public static final String INFO_DIRECTORY = "init-info";

    /** Filename contains the server certificates, including its private key. */
    public static final String KEYSTORE_FILE = "keystore.jks";

    /** Master password file name stores the password for secure key store.  */
    public static final String MASTERPASSWORD_FILE = "master-password";

    /** Filename contains the trusted certificates, including public keys. */
    public static final String TRUSTSTORE_FILE = "cacerts.jks";

    /** Filename contains most of the domain configuration. */
    public static final String DOMAIN_XML_FILE = "domain.xml";
}
