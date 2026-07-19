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


package org.jvnet.hk2.config;

import javax.xml.stream.Location;

import org.glassfish.hk2.api.HK2RuntimeException;

/**
 * Indicates a problem in the configuration value.
 *
 * @author Kohsuke Kawaguchi
 */
public class ConfigurationException extends HK2RuntimeException {
    /**
     * For serialization
     */
    private static final long serialVersionUID = -5739251253923553480L;
    
    private transient Location location = null;

    public ConfigurationException(String message) {
        super(message);
    }

    public ConfigurationException(String message, Throwable origin) {
        super(message, origin);
    }
    
    public ConfigurationException(String format, Object... args) {
        super(String.format(format,args));
    }

    /**
     * Sets the location.
     *
     * This value is not set in the constructor so that we don't need to
     * carry around {@link Dom} to everywhere.
     */
    void setLocation(Location location) {
        assert this.location==null;
        this.location = location;
    }

    /**
     * Indicates the source position of the configuration file
     * where the problem happened.
     */
    public Location getLocation() {
        return location;
    }

    public String getMessage() {
        if(location==null)
            return super.getMessage();
        return String.format("%s at %s line %d",
            super.getMessage(), location.getSystemId(), location.getLineNumber());
    }
}
