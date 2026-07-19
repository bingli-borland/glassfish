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


package com.sun.ejb.containers;

import javax.naming.*;
import javax.naming.spi.*;

import java.util.Hashtable;

import com.sun.ejb.EJBUtils;

/**
 * An object factory to handle Remote EJB 30 business interface
 * reference access.
 */

public class RemoteBusinessObjectFactory implements ObjectFactory {



    public Object getObjectInstance(Object obj, 
				    Name name, 
				    Context nameCtx,
				    Hashtable env) throws Exception 
    {

	InitialContext ic = new InitialContext(env);

	Reference ref = (Reference) obj;

	RefAddr refAddr = ref.get("url");

	Object genericRemoteHomeObj = ic.lookup((String) refAddr.getContent());

    String busInterface = ref.getClassName();
        
	return EJBUtils.lookupRemote30BusinessObject(genericRemoteHomeObj,
                                                     busInterface);
    }

}
