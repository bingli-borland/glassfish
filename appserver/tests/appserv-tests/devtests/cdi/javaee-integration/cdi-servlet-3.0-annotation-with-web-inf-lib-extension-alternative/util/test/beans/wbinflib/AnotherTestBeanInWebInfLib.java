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


package test.beans.wbinflib;

import javax.inject.Inject;

public class AnotherTestBeanInWebInfLib {
    @Inject
    TestBeanInWebInfLib twil; //Enabled alternative bean must be injected here, as this bean is within web-inf/lib BDA which has the enabled alternatives


    public String testInjection() {
        String ret = twil.testInjection();
        return ret; //"Alternative"
    }

}
