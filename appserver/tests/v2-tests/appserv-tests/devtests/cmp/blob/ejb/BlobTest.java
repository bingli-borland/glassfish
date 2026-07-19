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


package test;

import javax.ejb.*;
import java.util.*;

/**
 * @author mvatkina
 */

public interface BlobTest extends javax.ejb.EJBObject {
    public byte[] getBlb() throws java.rmi.RemoteException;

    public byte[] getByteblb() throws java.rmi.RemoteException;

    public byte[] getByteblb2() throws java.rmi.RemoteException;
}
