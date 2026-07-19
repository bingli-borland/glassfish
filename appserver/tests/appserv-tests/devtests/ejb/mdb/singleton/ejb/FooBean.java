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

@Stateless
public class FooBean implements FooRemoteIF {
    @EJB
    private StatusBean statusBean;

    public String foo() {
        return this.toString();
    }

    public List<String> getMessageBeanInstances() {
        return statusBean.getMessageBeanInstances();
    }
}
