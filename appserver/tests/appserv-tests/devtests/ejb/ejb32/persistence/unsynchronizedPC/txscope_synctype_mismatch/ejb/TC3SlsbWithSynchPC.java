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


package com.sun.s1asdev.ejb.ejb32.persistence.unsynchronizedPC.txscope_synctype_mismatch.ejb;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.SynchronizationType;

@Stateless
public class TC3SlsbWithSynchPC implements Tester{
    
    @PersistenceContext(unitName="lib/unsyncpc_txscope_synctype_mismatch-par.jar#em",
            synchronization = SynchronizationType.SYNCHRONIZED)
    EntityManager em;
    
    @EJB(beanName = "TC3SlsbWithUnSynchPC") 
    Finder finder;
    
    @Override
    public boolean doTest() {
        try {
            System.out.println("I am in TC3SlsbWithSynchPC.doTest");
            //expect NO exception thrown from finder.findPerson
            finder.findPerson("Tom");
            System.out.println("method TC3SlsbWithSynchPC.findPerson ends with no exception thrown");
            return true;
        } catch(Exception e) {
            e.printStackTrace();
            System.out.println("method TC3SlsbWithSynchPC.findPerson ends with unexpected exception thrown");
            //unexpected Exception
            return false;
        }
    }
}
