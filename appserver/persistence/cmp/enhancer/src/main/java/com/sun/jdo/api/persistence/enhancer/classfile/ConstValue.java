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
 * An abstract class serving as a common type for constants which
 * can be the target of ConstantValue attributes
 */

public abstract class ConstValue extends ConstBasic {
  /**
   * The constructor
   */
  ConstValue() { }

  /**
   * Return the descriptor string for the constant type.
   */
  public abstract String descriptor();
}
