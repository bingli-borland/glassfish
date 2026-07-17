/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.sun.s1asdev.ejb.mdb.singleton;

import javax.jms.*;
import javax.ejb.*;

public class MessageBean implements  MessageListener {
    @EJB
    private StatusBean statusBean;

    public void onMessage(Message message) {
        statusBean.addMessageBeanInstance(this.toString());
    }
}
