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


package test.ejb;

import javax.annotation.Resource;
import javax.ejb.Remote;
import javax.ejb.Stateless;

@Stateless(mappedName="sless_ejb")
@Remote(Sless.class)
public class SlessEJB implements Sless {

    @Override
    public void sayHello() {
        System.out.println("Hello");
    }
}
