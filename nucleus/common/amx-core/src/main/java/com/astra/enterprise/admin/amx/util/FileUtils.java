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
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
The API that should be used to output from a Cmd running within the framework.
 */
public final class FileUtils
{
    private FileUtils()
    {
    }

    public static String fileToString(final File src)
            throws FileNotFoundException, IOException
    {
        return fileToString(src, 32 * 1024);
    }

    public static String fileToString(final File src, final int readBufferSize)
            throws FileNotFoundException, IOException
    {
        final long length = src.length();
        if (length > 1024 * 1024 * 1024)
        {
            throw new IllegalArgumentException();
        }

        final char[] readBuffer = new char[readBufferSize];

        final StringBuilder result = new StringBuilder((int) length);
        FileReader in = null;

        try
        {
            in = new FileReader(src);
            while (true)
            {
                final int numRead = in.read(readBuffer, 0, readBufferSize);
                if (numRead < 0)
                {
                    break;
                }

                result.append(readBuffer, 0, numRead);
            }
        }
        finally
        {
            if (in != null) {
                in.close();
            }
        }

        return (result.toString());
    }

    public static void stringToFile(final String s, final File dest)
            throws IOException
    {
        final FileWriter out = new FileWriter(dest);

        try
        {
            out.write(s);
        }
        finally
        {
            out.close();
        }
    }

};


