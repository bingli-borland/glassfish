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


/**
 * SimpleStandardMBean.java
 *
 * Created on Sat Jul 02 01:54:54 PDT 2005
 */
package testmbeans;

/**
 * Interface SimpleStandardMBean
 * SimpleStandard Description
 * @author kedarm
 */
public interface SimpleStandardMBean
{
   /**
    * Get This is the Color Attribute.
    */
    public String getColor();

   /**
    * Set This is the Color Attribute.
    */
    public void setColor(String value);

   /**
    * Get This is the State Attribute
    */
    public boolean getState();

   /**
    * Set This is the State Attribute
    */
    public void setState(boolean value);

   /**
    * Greets someone
    *
    * @param name <code>String</code> The person to greet
    */
    public void greet(String name);

}
