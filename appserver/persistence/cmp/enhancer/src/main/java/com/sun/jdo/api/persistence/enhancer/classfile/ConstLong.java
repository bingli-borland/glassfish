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
 * Class representing a long constant in the constant pool of a class file
 */

public class ConstLong extends ConstValue {
  /* The tag value associated with ConstLong */
  public static final int MyTag = CONSTANTLong;

  /* The value */
  private long longValue;

  /* public accessors */

  /**
   * The tag of this constant entry
   */
  public int tag () { return MyTag; }

  /**
   * return the value associated with the entry
   */
  public long value() {
    return longValue;
  }

  /**
   * Return the descriptor string for the constant type.
   */
  public String descriptor() {
      return "J";//NOI18N
  }

  /**
   * A printable representation
   */
  public String toString () {
      return "CONSTANTLong(" + indexAsString() + "): " + //NOI18N
          "longValue(" + Long.toString(longValue) + ")";//NOI18N
  }

  /* package local methods */

  ConstLong (long i) {
    longValue = i;
  }

  void formatData (DataOutputStream b) throws IOException {
    b.writeLong(longValue);
  }

  static ConstLong read (DataInputStream input) throws IOException {
    return new ConstLong (input.readLong());
  }

  void resolve (ConstantPool p) { }


}

