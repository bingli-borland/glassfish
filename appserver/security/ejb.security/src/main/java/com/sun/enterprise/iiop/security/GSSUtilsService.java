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


package com.sun.enterprise.iiop.security;

import com.sun.enterprise.common.iiop.security.GSSUtilsContract;
import java.io.IOException;

import org.jvnet.hk2.annotations.Service;
import javax.inject.Singleton;
import sun.security.util.ObjectIdentifier;

/**
 *
 * @author Kumar
 */
@Service
@Singleton
public class GSSUtilsService implements GSSUtilsContract {

    public String dumpHex(byte[] octets) {
        return GSSUtils.dumpHex(octets);
    }

    public byte[] importName(ObjectIdentifier oid, byte[] externalName) throws IOException {
        return GSSUtils.importName(oid, externalName);
    }

    public byte[] createExportedName(ObjectIdentifier oid, byte[] extName) throws IOException {
        return GSSUtils.createExportedName(oid, extName);
    }

    public ObjectIdentifier GSSUP_MECH_OID() {
        return GSSUtils.GSSUP_MECH_OID;
    }
    /**
     * TODO:V3 temporarily putting it inside this contract
     * @return the ORB
    public Object getORB() {
        
    }*/

}
