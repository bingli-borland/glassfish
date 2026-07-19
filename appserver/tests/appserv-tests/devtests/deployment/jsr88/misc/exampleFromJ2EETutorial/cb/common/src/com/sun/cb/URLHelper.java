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


package com.sun.cb;
import java.util.ResourceBundle;
 
public final class URLHelper {

    public static final String getSaajURL() {

        ResourceBundle registryBundle =
           ResourceBundle.getBundle("com.sun.cb.CoffeeBreak");

        String saajURL = registryBundle.getString("saaj.url");


        return saajURL;

    } // getDate

    public static final String getEndpointURL() {

        ResourceBundle registryBundle =
           ResourceBundle.getBundle("com.sun.cb.CoffeeBreak");

        String endPointURL = registryBundle.getString("endpoint.url");


        return endPointURL;

    } // getDate

    public static final String getQueryURL() {

        ResourceBundle registryBundle =
           ResourceBundle.getBundle("com.sun.cb.CoffeeBreak");

        String queryURL = registryBundle.getString("query.url");


        return queryURL;

    } // getDate

    public static final String getPublishURL() {

        ResourceBundle registryBundle =
           ResourceBundle.getBundle("com.sun.cb.CoffeeBreak");

        String publishURL = registryBundle.getString("publish.url");

        return publishURL;

    } // getDate


} // class
