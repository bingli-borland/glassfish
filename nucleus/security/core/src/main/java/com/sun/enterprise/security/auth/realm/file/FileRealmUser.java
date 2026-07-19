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


package com.sun.enterprise.security.auth.realm.file;

import java.util.*;

import com.sun.enterprise.security.auth.realm.NoSuchRealmException;
import com.sun.enterprise.security.auth.realm.Realm;
import com.sun.enterprise.security.auth.realm.User;
import com.astra.enterprise.security.common.FileRealmHelper;


/**
 * Represents a FileRealm user.
 *
 *
 */
public class FileRealmUser implements User
{    
    FileRealmHelper.User user;
    Hashtable attributes = new Hashtable();
    String realm;
    /**
     * Constructor.
     *
     */
    public FileRealmUser(FileRealmHelper.User user, String realm)
    {
        this.user = user;
        this.realm = realm;
    }
    
    public String[] getGroups() {
        return user.getGroups();
    }
    
    /**
     * Returns the realm with which this user is associated
     *
     * @return Realm name.
     * @exception NoSuchRealmException if the realm associated this user
     *            no longer exist
     *
     */
    @Override
    public Realm getRealm() throws NoSuchRealmException
    {
	return Realm.getInstance(realm);
    }

    /**
     * Return the requested attribute for the user.
     * <P>Not really needed.
     *
     * @param key string identifies the attribute.
     */
    @Override
    public Object getAttribute (String key)
    {
        return attributes.get(key);
    }

    /**
     * Return the names of the supported attributes for this user.
     * <P>Not really needed.
     */
    @Override
    public Enumeration getAttributeNames () {
	return attributes.keys();
    }

    @Override
    public String getName() {
        return user.getName();
    }
}
