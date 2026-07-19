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


/*
 * $Header: /cvs/glassfish/appserv-api/src/java/com/sun/appserv/management/util/jmx/stringifier/ModelMBeanAttributeInfoStringifier.java,v 1.2 2007/05/05 05:31:05 tcfujii Exp $
 * $Revision: 1.2 $
 * $Date: 2007/05/05 05:31:05 $
 */
package com.astra.enterprise.admin.amx.util.jmx.stringifier;

public class ModelMBeanAttributeInfoStringifier
        extends MBeanAttributeInfoStringifier 
{
    public final static ModelMBeanAttributeInfoStringifier DEFAULT =
            new ModelMBeanAttributeInfoStringifier();

    public ModelMBeanAttributeInfoStringifier()
    {
        super();
    }

    public ModelMBeanAttributeInfoStringifier(MBeanFeatureInfoStringifierOptions options)
    {
        super(options);
    }

}
