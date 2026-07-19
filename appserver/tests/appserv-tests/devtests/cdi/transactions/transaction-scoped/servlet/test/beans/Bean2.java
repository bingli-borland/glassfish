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


package test.beans;

import test.servlet.TransactionScopedTestServlet;

import javax.annotation.PreDestroy;
import javax.enterprise.inject.spi.PassivationCapable;
import javax.transaction.TransactionScoped;
import java.io.Serializable;

@TransactionScoped
public class Bean2 implements PassivationCapable, Serializable {
    public String foo() {
        return this + ".foo()";
    }

    @PreDestroy
    public void preDestroy() {
        TransactionScopedTestServlet.bean2PreDestroyCalled = true;
    }

    @Override
    public String getId() {
        return "" + this;
    }
}
