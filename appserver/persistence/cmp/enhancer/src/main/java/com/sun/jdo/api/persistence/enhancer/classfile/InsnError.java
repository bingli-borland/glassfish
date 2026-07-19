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


package com.sun.jdo.api.persistence.enhancer.classfile;

/**
 * An exception thrown when an error occurs in encoding or decoding
 * instruction sequences
 */

public class InsnError extends RuntimeException {
  public InsnError(String s) {
    super(s);
  }
}
