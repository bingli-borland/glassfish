/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.sun.enterprise.config.modularity.customization;

/**
 * @author Masoud Kalali
 */
public class FileTypeDetails implements TokenTypeDetails {
    private FileExistCondition mustExist;
    public static enum FileExistCondition {MUST_EXIST, MUST_NOT_EXIST, NO_OP}

    public FileTypeDetails(FileExistCondition mustExist) {
        this.mustExist = mustExist;
    }

    public FileExistCondition getExistCondition() {
        return mustExist;
    }
}
