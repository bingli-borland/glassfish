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


/**
 * <BR> <I>$Source: /cvs/glassfish/appserv-core/src/java/com/sun/ejb/containers/util/pool/PoolException.java,v $</I>
 * @author     $Author: tcfujii $
 * @version    $Revision: 1.3 $ $Date: 2005/12/25 04:13:35 $
 */
 
package com.sun.ejb.containers.util.pool;

import java.io.PrintStream;
import java.io.PrintWriter;

public class PoolException
    extends RuntimeException
{
    Throwable throwable = null;
    
    public PoolException() {
        super();
    }
    
    public PoolException(String message) {
        super(message);
    }
    
    public PoolException(String message, Throwable throwable) {
        super(message);
        this.throwable = throwable;
    }
    
    public Throwable getThrowable() {
    	return this.throwable;
    }
    
    public void printStackTrace() {
    	printStackTrace(new PrintWriter(System.err));
    }
    
    public void printStackTrace(PrintStream ps) {
    	printStackTrace(new PrintWriter(ps));
    }
    
    public void printStackTrace(PrintWriter pw) {
    	if (throwable != null) {
            pw.println("PoolException: " + getMessage());
            throwable.printStackTrace(pw);
    	} else {
            super.printStackTrace(pw);
    	}
    }
    
}
