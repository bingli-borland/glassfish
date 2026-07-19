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


package com.sun.enterprise.admin.monitor.stats.lb;

// 
// This interface is the intersection of all generated methods.
// 

public interface CommonBean {
	public void changePropertyByName(String name, Object value);

	public com.sun.enterprise.admin.monitor.stats.lb.CommonBean[] childBeans(boolean recursive);

	public void childBeans(boolean recursive, java.util.List beans);

	public boolean equals(Object o);

	public Object fetchPropertyByName(String name);

	public int hashCode();

	public void readNode(org.w3c.dom.Node node);

	public String toString();

	public void validate() throws com.sun.enterprise.admin.monitor.stats.lb.LoadBalancerStats.ValidateException;

	public void writeNode(java.io.Writer out, String nodeName, String indent) throws java.io.IOException;

}
