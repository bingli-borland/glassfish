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

import java.io.PrintStream;

/**
 * InsnTarget is a pseudo-instruction which represents a branch target
 * in an instruction stream.
 */

public class InsnTarget extends Insn {

  private boolean branchTarget = false;

  public int nStackArgs() {
    return 0;
  }

  public int nStackResults() {
    return 0;
  }

  public String argTypes() {
      return "";//NOI18N
  }

  public String resultTypes() {
      return "";//NOI18N
  }

  public boolean branches() {
    return false;
  }

  public void setBranchTarget() {
    branchTarget = true;
  }

  /* not valid unless method instructions processed specially */
  public boolean isBranchTarget() {
    return branchTarget;
  }

  /**
   * Constructor
   */
  public InsnTarget() {
    super(opc_target, NO_OFFSET);
  }

  /* package local methods */

  void print (PrintStream out, int indent) {
    ClassPrint.spaces(out, indent);
    out.println(offset() + ":");//NOI18N
  }

  int store(byte buf[], int index) {
    return index;
  }

  int size() {
    return 0;
  }

  InsnTarget(int offset) {
    super(opc_target, offset);
  }

}

