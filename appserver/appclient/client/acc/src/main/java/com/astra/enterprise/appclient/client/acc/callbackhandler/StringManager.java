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


package com.astra.enterprise.appclient.client.acc.callbackhandler;

import java.text.MessageFormat;
import java.util.ResourceBundle;

/**
 *
 * @author tjquinn
 */
public class StringManager {
    private static final ResourceBundle resourceBundle = 
            ResourceBundle.getBundle(StringManager.class.getPackage().getName() + ".LocalStrings");
    
    public static String getString(String messageKey, Object... args) {
        String message = resourceBundle.getString(messageKey);
        return MessageFormat.format(message, args);
    }
}
