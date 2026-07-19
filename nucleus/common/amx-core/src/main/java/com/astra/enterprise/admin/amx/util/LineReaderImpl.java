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

import java.io.InputStream;
import java.io.InputStreamReader;

/**
Reads a line from the specified input stream, outputs
the prompt to System.out.
 */
public class LineReaderImpl implements LineReader
{
    final InputStreamReader mInputStreamReader;

    public LineReaderImpl(InputStream inputStream)
    {
        mInputStreamReader = new InputStreamReader(inputStream);
    }

    public String readLine(String prompt)
            throws java.io.IOException
    {
        final StringBuffer line = new StringBuffer();

        if (prompt != null)
        {
            System.out.print(prompt);
        }

        while (true)
        {
            final int value = mInputStreamReader.read();
            if (value < 0)
            {
                if (line.length() != 0)
                {
                    // read a line but saw EOF before a newline
                    break;
                }
                return (null);
            }

            final char theChar = (char) value;
            if (theChar == '\n')
            {
                break;
            }

            line.append(theChar);
        }

        return (line.toString().trim());
    }

}




