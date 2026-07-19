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
 * ContainerTypeOrApplicationType.java
 * $Id: ContainerTypeOrApplicationType.java,v 1.3 2006/11/08 20:55:16 harpreet Exp $
 * $Date: 2006/11/08 20:55:16 $
 * $Revision: 1.3 $
 */

package	com.sun.enterprise.admin.monitor.callflow;

public enum ContainerTypeOrApplicationType {
    WEB_CONTAINER, EJB_CONTAINER, ORB_CONTAINER,
    WEB_APPLICATION, EJB_APPLICATION, JAVA_PERSISTENCE,	OTHER;
}
