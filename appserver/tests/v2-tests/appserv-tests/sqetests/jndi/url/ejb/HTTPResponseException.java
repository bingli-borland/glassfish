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


package com.sun.s1peqe.jndi.url.ejb;

import java.net.*;
import java.io.*;

public class HTTPResponseException extends Exception {

   public HTTPResponseException() { }

   public HTTPResponseException(String msg) {
      super(msg);
   }

}
