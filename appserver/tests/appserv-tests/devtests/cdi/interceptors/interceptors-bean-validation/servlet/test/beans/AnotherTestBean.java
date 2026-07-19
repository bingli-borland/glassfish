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

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import javax.validation.constraints.NotNull;


/**
 * @author <a href="mailto:phil.zampino@oracle.com">Phil Zampino</a>
 */
@CDITest
public class AnotherTestBean {

    private TestProduct tp;


    @Inject
    public AnotherTestBean(@Preferred TestProduct testProduct) {
        this.tp = testProduct;
    }


    @PostConstruct
    public void log() {
        System.out.println("TestProduct injected: " + (tp != null));
    }


}
