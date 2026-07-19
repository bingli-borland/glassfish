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


package com.sun.enterprise.security.auth;

import com.sun.enterprise.util.*;
import javax.rmi.PortableRemoteObject;
import javax.rmi.CORBA.Tie;
import org.omg.CORBA.ORB;

/**
 * Just a Base class to make exporting remote objects a bit easier...
 * @author Harish Prabandham
 */

public class RemoteObject {
    private ORB orb;

    protected RemoteObject() {
	//TODO:V3 commented, uncomment later orb = ORBManager.getORB();
    }

    protected void exportObject(java.rmi.Remote remote)
    throws java.rmi.RemoteException {
        // create servant and tie
        PortableRemoteObject.exportObject(remote);
        Tie servantsTie = javax.rmi.CORBA.Util.getTie(remote);

        // Note: at this point the Tie doesnt have a delegate inside it,
        // so it is not really "exported".
        // The following call does orb.connect() which is the real exporting
        servantsTie.orb(orb);
    }

    java.rmi.Remote getStub(java.rmi.Remote remote)
    throws java.rmi.RemoteException {
	return PortableRemoteObject.toStub(remote);
    }
}





