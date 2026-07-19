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


package com.sun.enterprise.v3.admin.commands;

/** An interface to get the information about the JVM which the appserver is running.
 * This interface is intended to replace the traditional techniques to get thread
 * dump from a JVM. This is the interface of the MBean that will implement the 
 * JMX based techniques in JDK 1.5+ platform to get interesting information about
 * the JVM itself.
 */
public interface JVMInformationMBean {
    
    public String getThreadDump(String processName);
    
    public String getClassInformation(String processName);
    
    public String getMemoryInformation(String processName);
    
    public String getSummary(String processName);
    
    public String getLogInformation(String processName);
}
