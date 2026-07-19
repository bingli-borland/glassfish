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

@Transactional
@RequestScoped
@Preferred
public class DuplicateTestBean extends TestBean{

    public void m1() {
        System.out.println("TestBean::m1 called");
    }

    public void m2() {
        System.out.println("TestBean::m2 called");
    }

}
