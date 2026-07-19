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


package com.sun.s1asdev.ejb.perf.local2;

import javax.ejb.*;

public class BmpEJB implements EntityBean
{
    public BmpEJB(){}

    public String ejbCreate(String s) {
	return s;
    }

    public void ejbPostCreate(String s) {}

    public void notSupported() {}
    public void required() {}
    public void requiresNew() {}
    public void mandatory() {}
    public void never() {}
    public void supports() {}

    public void setEntityContext(EntityContext c)
    {}

    public void unsetEntityContext()
    {}

    public void ejbRemove() 
    {}

    public void ejbActivate() 
    {}

    public void ejbPassivate()
    {}

    public void ejbLoad()
    {}

    public void ejbStore()
    {}

    public String ejbFindByPrimaryKey(String s) {
	return s;
    }
}
