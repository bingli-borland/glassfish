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

import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintStream;

/**
Directs output to a file. Lazy initialization; the file
is not actually opened until output is sent.
 */
public final class FileOutput implements Output
{
    private volatile PrintStream mOut;

    private final File mFile;

    private final boolean mAppend;

    public FileOutput(final File f)
    {
        this(f, false);
    }

    public FileOutput(final File f, boolean append)
    {
        mOut = null;
        mFile = f;
        mAppend = append;
    }

    private void lazyInit()
    {
        if (mOut == null)
        {
            synchronized (this)
            {
                if (mOut == null)
                {
                    try
                    {
                        if ((!mAppend) && mFile.exists())
                        {
                            if (!mFile.delete()) {
                                throw new Exception("cannot delete file: " + mFile);
                            }
                        }

                        mOut = new PrintStream(new FileOutputStream(mFile, mAppend));
                    }
                    catch (Exception e)
                    {
                        // don't use System.out/err; possible infinite recursion
                        throw new RuntimeException("Can't create file: " + mFile +
                                                   ", exception = " + e);
                    }
                }
            }
        }
    }

    public void print(final Object o)
    {
        lazyInit();
        mOut.print(o.toString());
    }

    public void println(Object o)
    {
        lazyInit();
        mOut.println(o.toString());
    }

    public void printError(final Object o)
    {
        lazyInit();
        println("ERROR: " + o);
    }

    public boolean getDebug()
    {
        lazyInit();
        return (false);
    }

    public void printDebug(final Object o)
    {
        lazyInit();
        println("DEBUG: " + o);
    }

    public void close()
    {
        if (mOut != null)
        {
            try
            {
                mOut.close();
            }
            finally
            {
                mOut = null;
            }
        }
    }

};


