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


package com.sun.enterprise.security.store;

import com.astra.enterprise.api.admin.PasswordAliasStore;
import org.jvnet.hk2.annotations.Contract;

/**
 * Marker interface identifying a PasswordAliasStore implementation as one
 * used for storing domain-scoped password aliases.
 * 
 * @author tjquinn
 */
@Contract
public interface DomainScopedPasswordAliasStore extends PasswordAliasStore {
}
