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


package com.sun.enterprise.server.logging;

class LoggerInfoData {
    /**
     * Logger subsystem
     */
    private String subsystem;
    
    /**
     * Logger description
     */
    private String description;
    /**
     * Field to indicate whether logger is published. 
     */
    private boolean published;

    /**
     * Default constructor
     */
    public LoggerInfoData() {}
    
    public LoggerInfoData(String subsystem, String description, boolean published) {
        this.subsystem = subsystem;
        this.description = description;
        this.published = published;
    }

    public String getSubsystem() {
        return subsystem;
    }

    public void setSubsystem(String subsystem) {
        this.subsystem = subsystem;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isPublished() {
        return published;
    }

    public void setPublished(boolean published) {
        this.published = published;
    }

 }
