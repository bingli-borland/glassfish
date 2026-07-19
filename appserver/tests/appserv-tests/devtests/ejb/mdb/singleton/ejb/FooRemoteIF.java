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


package com.sun.s1asdev.ejb.mdb.singleton;

import javax.ejb.*;
import java.util.*;

@javax.ejb.Remote
public interface FooRemoteIF {
    public String foo();
    public List<String> getMessageBeanInstances();
}
