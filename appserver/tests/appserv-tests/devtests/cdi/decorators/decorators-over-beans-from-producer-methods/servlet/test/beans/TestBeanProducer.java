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

import javax.enterprise.context.RequestScoped;
import javax.enterprise.inject.New;
import javax.enterprise.inject.Produces;

public class TestBeanProducer {

    @Produces
    @ProducedAtRuntime
    @RequestScoped
    public TestBeanInterface getRuntimeTB(@New TestBeanImpl tbi) {
        return tbi;
    }

}
