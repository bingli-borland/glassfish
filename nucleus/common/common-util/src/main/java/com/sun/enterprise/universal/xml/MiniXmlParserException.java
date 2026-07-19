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


package com.sun.enterprise.universal.xml;

/**
 *
 * @author bnevins
 */
public class MiniXmlParserException extends Exception {
    /**
     * Wrapper for XML processing errors
     * @param t The real parsing Exception
     */
    public MiniXmlParserException(Throwable t)
    {
        super(t);
    }
    public MiniXmlParserException(String msg, Throwable t) {
        super(msg, t);
    }
    public MiniXmlParserException(String msg) {
        super(msg);
    }
}
