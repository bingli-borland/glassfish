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


package com.sun.enterprise.admin.launcher;

import com.sun.enterprise.universal.i18n.LocalStringsImpl;

/**
 * The one and only type of Exception that will be thrown out of this package.
 * I18N is wired in.  If a String message is found in the resource bundle, it will
 * use that String.  If not, it will use the String itself.
 * @author bnevins
 */
public class AstraLauncherException extends Exception {

    /**
     * 
     * @param msg The message is either pointing at a I18N key in the resource 
     * bundle or will be treated as a plain string.
     */
    public AstraLauncherException(String msg)
    {
        super(strings.get(msg));
    }

    /**
     * 
     * @param msg The message is either pointing at a I18N key in the resource 
     * bundle or will be treated as a plain string that will get formatted with
     * objs.
     * @param objs Objects used for formatting the message.
     */
    public AstraLauncherException(String msg, Object... objs)
    {
        super(strings.get(msg, objs));
    }

    /**
     * 
     * @param msg The message is either pointing at a I18N key in the resource 
     * bundle or will be treated as a plain string.
     * @param t The causing Throwable.
     */
    public AstraLauncherException(String msg, Throwable t)
    {
        super(strings.get(msg), t);
    }

    /**
     * 
     * @param msg The message is either pointing at a I18N key in the resource 
     * bundle or will be treated as a plain string that will get formatted with
     * objs.
     * @param t The causing Throwable.
     * @param objs Objects used for formatting the message.
     */
    public AstraLauncherException(String msg, Throwable t, Object... objs)
    {
        super(strings.get(msg, objs), t);
    }
    /**
     * 
     * @param t The causing Throwable.
     */
    public AstraLauncherException(Throwable t)
    {
        super(t);
    }
    private final static LocalStringsImpl strings = new LocalStringsImpl(AstraLauncherException.class);
}
