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


package com.sun.jdo.api.persistence.support;

/**
 * FieldMapping inteface is information of a column element for
 * external user.
 * @author Shing Wai Chan
 */
public interface FieldMapping {
    /**
     * This method will return int corresponding to java.sql.Types.
     */
    public int getColumnType();

    /**
     * This method will return the name of the column.
     */
    public String getColumnName();

    /**
     * This method return -1 if column length is unknown.
     */
    public int getColumnLength();
}
