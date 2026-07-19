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


package com.sun.enterprise.config.modularity;

import com.sun.enterprise.config.modularity.customization.CustomizationTokensProvider;

/**
 * A factory that creates a CustomizationTokensProvider so that it could be used to create list of customization tokens
 *
 * @author Masoud Kalali
 */
public class CustomizationTokensProviderFactory {

    public static CustomizationTokensProvider createCustomizationTokensProvider() {
        return new CustomizationTokensProvider();
    }
}
