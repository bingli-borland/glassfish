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
 * ComponentType.java
 * $Id: ComponentType.java,v 1.3 2006/11/08 20:55:16 harpreet Exp $
 * $Date: 2006/11/08 20:55:16 $
 * $Revision: 1.3 $
 */

package	com.sun.enterprise.admin.monitor.callflow;

public enum ComponentType {

    SERVLET {
	public String toString() { return "SERVLET"; }
    },

    SERVLET_FILTER {
	public String toString() { return "SERVLET_FILTER"; }
    },

    SLSB {
	public String toString() { return "STATELESS_SESSION_BEAN"; }
    },

    SFSB {
	public String toString() { return "STATEFUL_SESSION_BEAN"; }
    },

    BMP	{
	public String toString() { return "BEAN_MANAGED_PERSISTENCE"; }
    },

    CMP	{
	public String toString() {
	    return "CONTAINER_MANAGED_PERSISTENCE";
	}
    },

    MDB	{
	public String toString() { return "MESSAGE_DRIVEN_BEAN"; }
    },

    JPA	{
	public String toString () { return "JAVA_PERSISTENCE";}
    };

    public abstract String toString();
}
