/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package statelesshello;

import java.rmi.RemoteException;

public class StatelesshelloException extends Exception {
    
    public StatelesshelloException(String str) {
	super(str);
    }
    
}
