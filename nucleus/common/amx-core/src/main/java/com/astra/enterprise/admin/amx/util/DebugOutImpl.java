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


package com.astra.enterprise.admin.amx.util;

/**
 */
public class DebugOutImpl implements DebugOut
{
    private final String mID;

    private boolean mDebug;

    private DebugSink mSink;

    public DebugOutImpl(
            final String id,
            final boolean debug,
            final DebugSink sink)
    {
        mID = id;
        mDebug = debug;

        mSink = sink == null ? new DebugSinkImpl(System.out) : sink;
    }

    public DebugOutImpl(
            final String id,
            final boolean debug)
    {
        this(id, debug, null);
    }

    public String getID()
    {
        return mID;
    }

    public boolean getDebug()
    {
        return mDebug;
    }

    public void print(final Object o)
    {
        mSink.print("" + o);
    }

    public void println(Object o)
    {
        mSink.println("" + o);
    }

    public String toString(final Object... args)
    {
        return StringUtil.toString(", ", args);
    }

    public void setDebug(final boolean debug)
    {
        mDebug = debug;
    }

    public void debug(final Object... args)
    {
        if (getDebug())
        {
            mSink.println(toString(args));
        }
    }

    public void debugMethod(
            final String methodName,
            final Object... args)
    {
        if (getDebug())
        {
            debug(methodString(methodName, args));
        }
    }

    public void debugMethod(
            final String msg,
            final String methodName,
            final Object... args)
    {
        if (getDebug())
        {
            debug(methodString(methodName, args) + ": " + msg);
        }
    }

    public static String methodString(
            final String name,
            final Object... args)
    {
        String result = null;

        if (args == null || args.length == 0)
        {
            result = name + "()";
        }
        else
        {
            final String argsString = StringUtil.toString(", ", args);
            result = StringUtil.toString("", name, "(", argsString, ")");
        }

        return result;
    }

}




























