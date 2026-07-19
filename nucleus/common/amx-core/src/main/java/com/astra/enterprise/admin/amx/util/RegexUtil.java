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

import java.util.regex.Pattern;

/**
Useful utilities for regex handling
 */
public final class RegexUtil
{
    private RegexUtil()
    {
        // disallow instantiation
    }

    private final static char BACKSLASH = '\\';

    /**
    These characters will be escaped by wildcardToJavaRegex()
     */
    public static final String REGEX_SPECIALS = BACKSLASH + "[]^$?+{}()|-!";

    /**
    Converts each String to a Pattern using wildcardToJavaRegex

    @param exprs	String[] of expressions
    @return	Pattern[], one for each String
     */
    public static Pattern[] exprsToPatterns(final String[] exprs)
    {
        return (exprsToPatterns(exprs, 0));
    }

    /**
    Converts each String to a Pattern using wildcardToJavaRegex, passing the flags.

    @param exprs	String[] of expressions
    @param flags	flags to pass to Pattern.compile
    @return	Pattern[], one for each String
     */
    public static Pattern[] exprsToPatterns(final String[] exprs, int flags)
    {
        final Pattern[] patterns = new Pattern[exprs.length];

        for (int i = 0; i < exprs.length; ++i)
        {
            patterns[i] = Pattern.compile(wildcardToJavaRegex(exprs[i]), flags);
        }
        return (patterns);
    }

    /**
    Supports the single wildcard "*".  There is no support for searching for
    a literal "*".

    Convert a string to a form suitable for passing to java.util.regex.
     */
    public static String wildcardToJavaRegex(String input)
    {
        String converted = input;

        if (input != null)
        {
            final int length = input.length();
            final StringBuffer buf = new StringBuffer();

            for (int i = 0; i < length; ++i)
            {
                final char theChar = input.charAt(i);

                if (theChar == '.')
                {
                    buf.append("[.]");
                }
                else if (theChar == '*')
                {
                    buf.append(".*");
                }
                else if (REGEX_SPECIALS.indexOf(theChar) >= 0)
                {
                    // '[' begins a set of characters
                    buf.append("" + BACKSLASH + theChar);
                }
                else
                {
                    buf.append(theChar);
                }
            }

            converted = buf.toString();

        }
        return (converted);
    }

}

