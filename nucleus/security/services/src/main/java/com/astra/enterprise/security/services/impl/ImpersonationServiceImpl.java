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


package com.astra.enterprise.security.services.impl;

import java.security.Principal;
import java.util.Set;
import java.util.logging.Logger;

import javax.inject.Singleton;
import javax.security.auth.Subject;
import javax.security.auth.login.LoginException;

import com.astra.enterprise.security.common.Group;
import com.astra.enterprise.security.common.PrincipalImpl;
import com.astra.enterprise.security.services.api.authentication.ImpersonationService;
import com.astra.enterprise.security.services.common.Secure;
import org.jvnet.hk2.annotations.Service;

/**
 * The Impersonation Service Implementation.
 * 
 * @author jazheng
 */
@Service(name="impersonationService")
@Singleton
@Secure(accessPermissionName = "security/service/impersonation/simple")
public class ImpersonationServiceImpl implements ImpersonationService {

  static final Logger LOG = Logger
      .getLogger(ImpersonationServiceImpl.class.getName());

  @Override
  public Subject impersonate(String user, String[] groups, Subject subject,
      boolean virtual) throws LoginException {

    // Use the supplied Subject or create a new Subject
    final Subject _subject = 
      (subject != null)? subject: new Subject();
    
    if (user == null || user.isEmpty()) {
      return _subject;
    }
    
    // TODO - Add support for virtual = false after IdentityManager
    // is available in open source 
    if (!virtual) {
      throw new UnsupportedOperationException(
          "Use of non-virtual parameter is not supported");
    } else {
      // Build the Subject
      Set<Principal> principals = _subject.getPrincipals();
      principals.add(new PrincipalImpl(user));
      if (groups != null) {
        for (String group: groups) {
          principals.add(new Group(group));
        }
      }
    }
 
    // Return the impersonated Subject
    return _subject;
  }
}
