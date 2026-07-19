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


package corba;

import java.rmi.RemoteException;
import javax.rmi.PortableRemoteObject;

public class RemoteTestImpl extends PortableRemoteObject implements RemoteTest {

    public RemoteTestImpl() throws RemoteException {
        super();
    }

    public void ping() {
    }

}
