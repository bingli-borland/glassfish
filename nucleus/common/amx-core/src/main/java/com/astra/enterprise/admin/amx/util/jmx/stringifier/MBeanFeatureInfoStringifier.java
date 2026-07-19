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


package com.astra.enterprise.admin.amx.util.jmx.stringifier;

import java.lang.reflect.Array;
import javax.management.MBeanParameterInfo;
import com.astra.enterprise.admin.amx.util.ClassUtil;
import com.astra.enterprise.admin.amx.util.stringifier.ArrayStringifier;

public class MBeanFeatureInfoStringifier
{
    final MBeanFeatureInfoStringifierOptions mOptions;

    public static final MBeanFeatureInfoStringifierOptions DEFAULT =
            new MBeanFeatureInfoStringifierOptions(true, ",");

    static final String sOperationDelimiter = ",";

    MBeanFeatureInfoStringifier()
    {
        mOptions = DEFAULT;
    }

    MBeanFeatureInfoStringifier(MBeanFeatureInfoStringifierOptions options)
    {
        mOptions = options;
    }

    static String getPresentationTypeString(String type)
    {
        return (ClassUtil.getFriendlyClassname(type));
    }

    static String paramsToString(final MBeanParameterInfo[] params, final MBeanFeatureInfoStringifierOptions options)
    {
        String result;

        if (Array.getLength(params) != 0)
        {
            result = ArrayStringifier.stringify(params,
                    options.mArrayDelimiter,
                    new MBeanParameterInfoStringifier(options));
        }
        else
        {
            result = "void";
        }
        return (result);
    }

}
