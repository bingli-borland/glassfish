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
Provides a variety of useful utilities for computing hashCode().
 */
public final class ObjectUtil
{
    private ObjectUtil()
    {
        // disallow instantiation
    }

    public static int hashCode(final boolean value)
    {
        return value ? 1 : 0;
    }

    public static int hashCode(final Object... items)
    {
        int result = 0;

        for (final Object item : items)
        {
            result ^= hashCode(item);
        }
        return result;
    }

    public static int hashCode(final Object o)
    {
        return o == null ? 0 : o.hashCode();
    }

    public static int hashCode(final long value)
    {
        return (int) value ^ (int) (value >> 32);
    }

    public static int hashCode(final double value)
    {
        return Double.valueOf(value).hashCode();
    }

    public static boolean equals(final Object s1, final Object s2)
    {
        boolean equals;

        if (s1 == s2)
        {
            equals = true;
        }
        else if (s1 != null)
        {
            equals = s1.equals(s2);
        }
        else
        {
            // s1 is null and s2 isn't
            equals = false;
        }

        return equals;
    }

}

