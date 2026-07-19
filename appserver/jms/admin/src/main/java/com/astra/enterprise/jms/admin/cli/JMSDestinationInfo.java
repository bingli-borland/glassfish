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


package com.astra.enterprise.jms.admin.cli;

import java.io.Serializable;
import java.util.Properties;


/**
    A class representing the <code> information </code> on one JMS destination
    created by the JMS provider.

   @author  Isa Hashim
    @version  1.0
*/

public class JMSDestinationInfo implements Serializable
{
    private String	destName,
			destType;
    private Properties	attrs;

    public JMSDestinationInfo (String destName, String destType)
    {
       //todo: need to enabel this
       // ArgChecker.checkValid(destName, "destName",
         //                     StringValidator.getInstance()); //noi18n
        //ArgChecker.checkValid(destType, "destType",
          //                    StringValidator.getInstance()); //noi18n

        this.destName = destName;
        this.destType = destType;
        this.attrs = new Properties();
    }

    public JMSDestinationInfo (String destName, String destType, Properties attrs)
    {
        this(destName, destType);
        //ArgChecker.checkValid(attrs, "attrs"); //noi18n
        this.attrs = attrs;
    }

    public String getDestinationName()  {
        return (destName);
    }

    public String getDestinationType()  {
        return (destType);
    }

    public Properties getAttrs()  {
        return (attrs);
    }

    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append(destName);
        sb.append(' ');
        sb.append(destType);
        sb.append(' ');
        sb.append(attrs);
        return sb.toString();
    }
}
