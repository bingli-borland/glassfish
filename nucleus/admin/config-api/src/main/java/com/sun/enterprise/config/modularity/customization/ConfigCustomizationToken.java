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


package com.sun.enterprise.config.modularity.customization;

/**
 * Will carry a set of four strings which will be used during domain creation to find what initial values are required by a config bean to acquire them during the domain creation process.
 *
 * @author Masoud Kalali
 */
public class ConfigCustomizationToken {

    public static enum CustomizationType {PORT, FILE, STRING}

    private String name;
    private String title;
    private String description;
    private String value;
    private String validationExpression;
    private TokenTypeDetails tokenTypeDetails;
    private CustomizationType customizationType;

    public ConfigCustomizationToken(String name, String title, String description, String value,
                                    String validationExpression, TokenTypeDetails tokenTypeDetails, CustomizationType customizationType) {
        this.name = name;
        this.title = title;
        this.description = description;
        this.value = value;
        this.validationExpression = validationExpression;
        this.tokenTypeDetails = tokenTypeDetails;
        this.customizationType = customizationType;
    }

    public String getValidationExpression() {
        return validationExpression;
    }

    public TokenTypeDetails getTokenTypeDetails() {
        return tokenTypeDetails;
    }

    public CustomizationType getCustomizationType() {
        return customizationType;
    }

    public String getName() {
        return name;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String tokenValue){
        this.value=tokenValue;
    }
}

