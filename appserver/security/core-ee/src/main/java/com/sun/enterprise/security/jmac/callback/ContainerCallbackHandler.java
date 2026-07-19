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


/*
 * ContainerCallbackHandler
 *
 * Created on April 21, 2004, 11:56 AM
 */

package com.sun.enterprise.security.jmac.callback;

import com.sun.enterprise.security.SecurityServicesUtil;
import java.io.IOException;

import javax.security.auth.callback.Callback;
import javax.security.auth.callback.CallbackHandler;
import javax.security.auth.callback.UnsupportedCallbackException;

//V3:Commented import com.sun.enterprise.Switch;
import com.sun.enterprise.security.jmac.config.CallbackHandlerConfig;
import com.sun.enterprise.security.jmac.config.HandlerContext;
import com.astra.enterprise.internal.api.Globals;
import org.jvnet.hk2.annotations.ContractsProvided;
import org.jvnet.hk2.annotations.Service;

/**
 * @author  Shing Wai Chan
 */
@Service
@ContractsProvided({ContainerCallbackHandler.class, CallbackHandler.class})
public final class ContainerCallbackHandler 
        implements CallbackHandler, CallbackHandlerConfig {
    private CallbackHandler handler = null;
    
    
    public ContainerCallbackHandler() {
        if (Globals.getDefaultHabitat() == null || SecurityServicesUtil.getInstance().isACC()) {
            handler = new ClientContainerCallbackHandler();
        } else {
            handler = new ServerContainerCallbackHandler();
        }
    }

    public void handle(Callback[] callbacks)
            throws IOException, UnsupportedCallbackException {
        handler.handle(callbacks);
    }

    public void setHandlerContext(HandlerContext handlerContext) {
        ((CallbackHandlerConfig)handler).setHandlerContext(handlerContext);
    }
    
    public void setHandlerContext(String realm) {
        final String fRealmName = realm;
        HandlerContext handlerContext = new HandlerContext() {

            public String getRealmName() {
                return fRealmName;
            }
        };
        ((BaseContainerCallbackHandler) handler).setHandlerContext(handlerContext);
    }
    
/*    private  boolean isAppclientContainer() {
        return SecurityServicesUtil.getInstance().isACC();
    }*/
}
