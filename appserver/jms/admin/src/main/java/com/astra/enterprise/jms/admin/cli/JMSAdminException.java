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


package com.astra.enterprise.jms.admin.cli;


/**
 */
public class JMSAdminException extends Exception
{

    /**
     * Exception reference
     **/
    private volatile Exception linkedException;
    private String _message = null;

    /**
     * Constructs an JMSAdminException object
     */
    public JMSAdminException()
    {
        super();
        linkedException = null;
    }

    /**
     * Constructs an JMSAdminException object
     * @param message Exception message
     */
    public JMSAdminException(String message)
    {
        super(message);
	_message = message;
        linkedException = null;
    }

    /**
     * Gets the exception linked to this one
     *
     * @return the linked Exception, null if none
     **/
    public Exception getLinkedException() {
        return (linkedException);
    }

    /**
     * Adds a linked Exception
     *
     * @param ex       the linked Exception
     **/
    public void setLinkedException(Exception ex) {
        linkedException = ex;
    }

    /**
     * Returns the message along with the message from any linked exception.
     *
     **/
    public String getMessage() {
	String retString = null;

	// Return the message of this exception.
	if (_message != null) {
	   retString = _message;
	}

	// Append any message from the linked exception.
	Exception localLinkedException = linkedException;
	if (localLinkedException != null && localLinkedException.getMessage() != null) {
	    if (retString != null) {
	        retString += retString + "\n" + localLinkedException.getMessage();
	    } else {
	        retString = localLinkedException.getMessage();
	    }
	}

	return retString;

    }

}
