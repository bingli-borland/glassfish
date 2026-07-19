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


package test.com.sun.jaspic.config;

import java.util.Map;
import javax.security.auth.Subject;
import javax.security.auth.callback.CallbackHandler;
import javax.security.auth.message.AuthException;
import javax.security.auth.message.AuthStatus;
import javax.security.auth.message.MessageInfo;
import javax.security.auth.message.MessagePolicy;
import javax.security.auth.message.module.ClientAuthModule;

/**
 *
 * @author Ron Monzillo
 */
public class SampleClientAuthModule implements ClientAuthModule {

    public void initialize(MessagePolicy mp, MessagePolicy mp1, CallbackHandler ch, Map map) throws AuthException {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public Class[] getSupportedMessageTypes() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public AuthStatus secureRequest(MessageInfo mi, Subject sbjct) throws AuthException {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public AuthStatus validateResponse(MessageInfo mi, Subject sbjct, Subject sbjct1) throws AuthException {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void cleanSubject(MessageInfo mi, Subject sbjct) throws AuthException {
        throw new UnsupportedOperationException("Not supported yet.");
    }

}
