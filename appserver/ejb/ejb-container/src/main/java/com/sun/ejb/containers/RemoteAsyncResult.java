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


package com.sun.ejb.containers;

import java.io.Serializable;

/**
 * This class stores the result of an async Future operation.
 *
 * @author Kenneth Saks
 */
public class RemoteAsyncResult implements Serializable {

    public Long asyncID;
    public Object resultValue;
    public Throwable resultException;

}
