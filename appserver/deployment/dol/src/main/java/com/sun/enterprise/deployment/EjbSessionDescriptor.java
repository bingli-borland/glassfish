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


package com.sun.enterprise.deployment;

import java.util.Set;

public interface EjbSessionDescriptor extends EjbDescriptor {
    /** The Session type String.*/
    String TYPE = "Session";

    String STATELESS = "Stateless";
    String STATEFUL = "Stateful";
    String SINGLETON = "Singleton";

    String getSessionType();

    boolean isStateless();

    boolean isStateful();

    boolean isSingleton();

    boolean hasRemoveMethods();

    boolean isPassivationCapable();

    Set<MethodDescriptor> getRemoveMethodDescriptors();

    String getPortableJndiName(String clientViewType);

}
