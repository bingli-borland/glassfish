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


package test.ejb.nointerfacebeanview;

import javax.ejb.Stateless;


@Stateless
public class TestNoInterfaceEJB  {
  public boolean m1DefinedInInterface() {
    System.out.println("no interface bean: m1");
    return true;
  }

  public boolean m2DefinedInSuperClass(){
    System.out.println("no interface bean: m2");
    return true;
  }
    public boolean m3DefinedInEJB() {
        System.out.println("no interface ejb: m3");
        return true;
    }

}
