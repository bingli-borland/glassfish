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
 * GenericAttribute represents a class attribute in a class file which
 * is not recognized as any supported attribute type.  These attributes
 * are maintained, and are not modified in any way.
 */

public class GenericAttribute extends ClassAttribute {

  /* The bytes of the attribute following the name */
  byte attributeBytes[];

  /* public accessors */

  /**
   * constructor
   */
  public GenericAttribute(ConstUtf8 attrName, byte attrBytes[]) {
    super(attrName);
    attributeBytes = attrBytes;
  }

  void write(DataOutputStream out) throws IOException {
    out.writeShort(attrName().getIndex());
    out.writeInt(attributeBytes.length);
    out.write(attributeBytes, 0, attributeBytes.length);
  }

  void print(PrintStream out, int indent) {
    ClassPrint.spaces(out, indent);
    out.println("Generic Attribute(" + attrName().asString() + "): " +//NOI18N
               Integer.toString(attributeBytes.length) +
                " in length");//NOI18N
    for (int i=0; i<attributeBytes.length; i++) {
      if ((i % 16) == 0) {
	if (i != 0) 
	  out.println();
	out.print(i + " :");//NOI18N
      }
      out.print(" " + Integer.toString((attributeBytes[i] & 0xff), 16));//NOI18N
    }
    out.println();
  }
}

