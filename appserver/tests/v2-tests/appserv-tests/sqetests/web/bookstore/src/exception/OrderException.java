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


package exception;


/** This application exception indicates that an order cannot be completed.
 */
public class OrderException extends Exception {
    public OrderException() {
    }

    public OrderException(String msg) {
        super(msg);
    }
}
