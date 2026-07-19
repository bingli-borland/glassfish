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
 * SimpleStandard.java
 *
 * Created on Sat Jul 02 01:54:54 PDT 2005
 */
package testmbeans;
import javax.management.*;

/**
 * Class SimpleStandard
 * SimpleStandard Description
 */
public class SimpleStandard implements SimpleStandardMBean, NotificationEmitter
{
    /** Attribute : Color */
    private String color = null;

    /** Attribute : State */
    private boolean state = false;

   /* Creates a new instance of SimpleStandard */
    public SimpleStandard()
    {
    }

   /**
    * Get This is the Color Attribute.
    */
    public String getColor()
    {
        return color;
    }

   /**
    * Set This is the Color Attribute.
    */
    public void setColor(String value)
    {
        color = value;
    }

   /**
    * Get This is the State Attribute
    */
    public boolean getState()
    {
        return state;
    }

   /**
    * Set This is the State Attribute
    */
    public void setState(boolean value)
    {
        state = value;
    }

   /**
    * Greets someone
    * @param name <code>String</code> The person to greet
    */
    public void greet(String name)
    {
        System.out.println("Hello, " + name);
    }

   /**
    * MBean Notification support
    * You shouldn't update these methods
    */
    // <editor-fold defaultstate="collapsed" desc=" Generated Code ">
    public void addNotificationListener(NotificationListener listener,
       NotificationFilter filter, Object handback)
       throws IllegalArgumentException {
         broadcaster.addNotificationListener(listener, filter, handback);
    }

    public MBeanNotificationInfo[] getNotificationInfo() {
         return new MBeanNotificationInfo[] {
               new MBeanNotificationInfo(new String[] {
                      AttributeChangeNotification.ATTRIBUTE_CHANGE},
                      javax.management.AttributeChangeNotification.class.getName(),
                      "Usual Attribute Change Notification")
                };
    }

    public void removeNotificationListener(NotificationListener listener)
       throws ListenerNotFoundException {
         broadcaster.removeNotificationListener(listener);
    }

    public void removeNotificationListener(NotificationListener listener,
       NotificationFilter filter, Object handback)
       throws ListenerNotFoundException {
         broadcaster.removeNotificationListener(listener, filter, handback);
    }
    // </editor-fold> 

    private synchronized long getNextSeqNumber() {
         return seqNumber++;
    }

    private long seqNumber;
    private final NotificationBroadcasterSupport broadcaster =
               new NotificationBroadcasterSupport();
   
}
