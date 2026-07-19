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

import java.io.*;

/**
 * A really simple class with printing utilities
 */

class ClassPrint {
  /**
   * Print 'nspaces' spaces to the print stream
   */
  public static void spaces(PrintStream ps, int nspaces) {
    while (nspaces-- > 0)
      ps.print(' ');
  }
}
