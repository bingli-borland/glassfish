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


 package com.sun.jts.jta;
 
 import javax.transaction.xa.*;

 /**
  * This interface extends JTA XAResource interface and defines
  * new methods for thread association support and resource
  * initialization.
  */

public interface NativeXAResource extends XAResource {

    // added functionality for thread management

    /**
     *  Opens the RM for the calling thread (xa_open).
     */
     public void open() throws XAException;

    /**
     *  Closes the RM for the calling thread (xa_close).
     */
    public void close() throws XAException;

    /**
     * checks if the thread has opened (xa_open) the RM atleast once.
     *
     * @param thread the thread to be checked for resource initialization.
     *
     * @return true if the thread has opened the resource (RM) atleast once.
     */
    public boolean isInitialized(Thread thread);

    /**
     * enlist the JDBC connection in XA (needed to support MSSQLServer)
     * this should be called once per connection per transaction
     */
    public void enlistConnectionInXA();
}
