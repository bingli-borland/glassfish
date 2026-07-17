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


package com.sun.enterprise.common.iiop.security;

import java.io.IOException;
import org.jvnet.hk2.annotations.Contract;
import sun.security.util.ObjectIdentifier;

/**
 *
 * @author Kumar
 */
@Contract
public interface GSSUtilsContract {
    
    public String dumpHex(byte[] octets);

    public byte[] importName(ObjectIdentifier oid, byte[] externalName)
	throws IOException;
    public byte[] createExportedName(ObjectIdentifier oid, byte[] extName)
	throws IOException;
    public ObjectIdentifier GSSUP_MECH_OID();
    
}
